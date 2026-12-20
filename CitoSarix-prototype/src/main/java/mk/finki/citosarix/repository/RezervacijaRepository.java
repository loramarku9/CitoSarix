package mk.finki.citosarix.repository;

import mk.finki.citosarix.model.Termin;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import mk.finki.citosarix.model.BaranjeRezervacija;
import java.math.BigDecimal;
import java.time.LocalTime;

@Repository
public class RezervacijaRepository {

    private final JdbcTemplate jdbcTemplate;

    public RezervacijaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Termin> findSlobodniTermini(Long ponudaId, LocalDate datum) {

        String sql = """
                WITH ponuda AS (
                    SELECT majstor_id, proceneto_vremetraenje
                    FROM project.ponudi_uslugi
                    WHERE ponuda_id = ? AND aktivna = TRUE
                ),
                zafateni AS (
                    SELECT r.datum_pochetok + r.vreme_pochetok AS pochetok,
                           r.datum_pochetok + r.vreme_pochetok
                           + r.proceneto_vremetraenje * INTERVAL '1 minute' AS kraj
                    FROM project.rezervacii r
                    JOIN project.ponudi_uslugi p USING (ponuda_id)
                    WHERE p.majstor_id = (SELECT majstor_id FROM ponuda)
                    AND r.status IN ('POTVRDENA', 'REALIZIRANA')

                    UNION ALL

                    SELECT s.datum_pochetok + s.vreme_pochetok,
                           s.datum_pochetok + s.vreme_pochetok
                           + s.vremetraenje * INTERVAL '1 minute'
                    FROM project.sesii_kursevi s
                    JOIN project.kursevi k USING (kurs_id)
                    WHERE k.instruktor_id = (SELECT majstor_id FROM ponuda)
                    AND k.status_kurs <> 'OTKAZAN'

                    UNION ALL

                    SELECT rr.datum_pochetok + rr.vreme_pochetok,
                           rr.datum_kraj + rr.vreme_kraj
                    FROM project.rabotni_rasporedi rr
                    WHERE rr.majstor_id = (SELECT majstor_id FROM ponuda)
                    AND rr.dostapen = FALSE
                ),
                termini AS (
                    SELECT rr.raspored_id,
                           gs.pochetok,
                           gs.pochetok
                           + p.proceneto_vremetraenje * INTERVAL '1 minute' AS kraj
                    FROM project.rabotni_rasporedi rr
                    JOIN ponuda p USING (majstor_id)
                    CROSS JOIN LATERAL generate_series(
                        GREATEST(
                            rr.datum_pochetok + rr.vreme_pochetok,
                            CAST(? AS DATE)::timestamp
                        ),
                        rr.datum_kraj + rr.vreme_kraj
                        - p.proceneto_vremetraenje * INTERVAL '1 minute',
                        INTERVAL '30 minutes'
                    ) AS gs(pochetok)
                    WHERE rr.dostapen = TRUE
                    AND CAST(? AS DATE) BETWEEN rr.datum_pochetok AND rr.datum_kraj
                )
                SELECT t.raspored_id, t.pochetok, t.kraj
                FROM termini t
                WHERE CAST(t.pochetok AS DATE) = ?
                AND t.pochetok > LOCALTIMESTAMP
                AND NOT EXISTS (
                    SELECT 1
                    FROM zafateni z
                    WHERE t.pochetok < z.kraj
                    AND t.kraj > z.pochetok
                )
                ORDER BY t.pochetok
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new Termin(
                                rs.getLong("raspored_id"),
                                rs.getObject("pochetok", LocalDateTime.class),
                                rs.getObject("kraj", LocalDateTime.class)
                        ),
                ponudaId, datum, datum, datum
        );
    }
    public Long kreirajRezervacija(
            Long klientId,
            Long ponudaId,
            Long rasporedId,
            LocalDateTime pochetok,
            String opisProblem,
            String ulica,
            String broj,
            String grad) {

        String sql = """
            WITH izbor AS (
                SELECT p.ponuda_id,
                       p.majstor_id,
                       p.proceneto_vremetraenje,
                       rr.raspored_id,
                       rr.datum_pochetok + rr.vreme_pochetok AS od,
                       rr.datum_kraj + rr.vreme_kraj AS do_kraj,
                       CAST(? AS TIMESTAMP) AS pochetok
                FROM project.ponudi_uslugi p
                JOIN project.rabotni_rasporedi rr USING (majstor_id)
                WHERE p.ponuda_id = ?
                AND rr.raspored_id = ?
                AND p.aktivna = TRUE
                AND rr.dostapen = TRUE
            ),
            intervali AS (
                SELECT *,
                       pochetok + proceneto_vremetraenje
                       * INTERVAL '1 minute' AS kraj
                FROM izbor
            ),
            novo AS (
                INSERT INTO project.rezervacii (
                    klient_id,
                    ponuda_id,
                    raspored_id,
                    opis_problem,
                    ulica,
                    broj,
                    grad,
                    proceneto_vremetraenje,
                    datum_pochetok,
                    vreme_pochetok
                )
                SELECT ?,
                       i.ponuda_id,
                       i.raspored_id,
                       ?, ?, ?, ?,
                       i.proceneto_vremetraenje,
                       CAST(i.pochetok AS DATE),
                       CAST(i.pochetok AS TIME)
                FROM intervali i
                WHERE i.pochetok > LOCALTIMESTAMP
                AND i.pochetok >= i.od
                AND i.kraj <= i.do_kraj

                AND NOT EXISTS (
                    SELECT 1
                    FROM project.rezervacii r
                    JOIN project.ponudi_uslugi p USING (ponuda_id)
                    WHERE p.majstor_id = i.majstor_id
                    AND r.status IN ('POTVRDENA', 'REALIZIRANA')
                    AND r.datum_pochetok + r.vreme_pochetok < i.kraj
                    AND r.datum_pochetok + r.vreme_pochetok
                        + r.proceneto_vremetraenje
                        * INTERVAL '1 minute' > i.pochetok
                )

                AND NOT EXISTS (
                    SELECT 1
                    FROM project.sesii_kursevi s
                    JOIN project.kursevi k USING (kurs_id)
                    WHERE k.instruktor_id = i.majstor_id
                    AND k.status_kurs <> 'OTKAZAN'
                    AND s.datum_pochetok + s.vreme_pochetok < i.kraj
                    AND s.datum_pochetok + s.vreme_pochetok
                        + s.vremetraenje
                        * INTERVAL '1 minute' > i.pochetok
                )

                AND NOT EXISTS (
                    SELECT 1
                    FROM project.rabotni_rasporedi rr
                    WHERE rr.majstor_id = i.majstor_id
                    AND rr.dostapen = FALSE
                    AND rr.datum_pochetok + rr.vreme_pochetok < i.kraj
                    AND rr.datum_kraj + rr.vreme_kraj > i.pochetok
                )

                RETURNING rezervacija_id, ponuda_id
            )
            INSERT INTO project.izvestuvanja (
                primac_id,
                rezervacija_id,
                naslov,
                poraka,
                tip
            )
            SELECT p.majstor_id,
                   n.rezervacija_id,
                   'Novo baranje',
                   'Imate novo baranje.',
                   'NOVA_REZERVACIJA'
            FROM novo n
            JOIN project.ponudi_uslugi p USING (ponuda_id)
            RETURNING rezervacija_id
            """;

        List<Long> ids = jdbcTemplate.queryForList(
                sql,
                Long.class,
                pochetok,
                ponudaId,
                rasporedId,
                klientId,
                opisProblem,
                ulica,
                broj,
                grad
        );

        return ids.isEmpty() ? null : ids.get(0);
    }
    public List<BaranjeRezervacija> findBaranja(Long majstorId) {

        String sql = """
            SELECT r.rezervacija_id,
                   k.ime,
                   k.prezime,
                   t.naziv,
                   r.opis_problem,
                   r.ulica,
                   r.broj,
                   r.grad,
                   r.datum_pochetok,
                   r.vreme_pochetok,
                   r.proceneto_vremetraenje,
                   p.orientaciona_cena
            FROM project.rezervacii r
            JOIN project.ponudi_uslugi p USING (ponuda_id)
            JOIN project.tipovi_uslugi t USING (tip_usluga_id)
            JOIN project.korisnici k
                ON r.klient_id = k.korisnik_id
            WHERE p.majstor_id = ?
            AND r.status = 'VO_ISCEKUVANJE'
            ORDER BY r.datum_kreiranje DESC
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new BaranjeRezervacija(
                                rs.getLong("rezervacija_id"),
                                rs.getString("ime"),
                                rs.getString("prezime"),
                                rs.getString("naziv"),
                                rs.getString("opis_problem"),
                                rs.getString("ulica"),
                                rs.getString("broj"),
                                rs.getString("grad"),
                                rs.getObject("datum_pochetok", LocalDate.class),
                                rs.getObject("vreme_pochetok", LocalTime.class),
                                rs.getInt("proceneto_vremetraenje"),
                                rs.getBigDecimal("orientaciona_cena")
                        ),
                majstorId
        );
    }

    public boolean predloziPonuda(
            Long rezervacijaId,
            Long majstorId,
            BigDecimal cena,
            Integer vremetraenje) {

        String sql = """
            WITH promeneta AS (
                UPDATE project.rezervacii r
                SET proceneta_cena = ?,
                    proceneto_vremetraenje = ?,
                    status = 'CEKA_POTVRDA_OD_KLIENT'
                FROM project.ponudi_uslugi p
                WHERE r.ponuda_id = p.ponuda_id
                AND p.majstor_id = ?
                AND r.rezervacija_id = ?
                AND r.status IN (
                    'VO_ISCEKUVANJE',
                    'CEKA_POTVRDA_OD_KLIENT'
                )
                RETURNING r.rezervacija_id,
                          r.klient_id,
                          r.proceneta_cena,
                          r.proceneto_vremetraenje
            )
            INSERT INTO project.izvestuvanja (
                primac_id,
                rezervacija_id,
                naslov,
                poraka,
                tip
            )
            SELECT klient_id,
                   rezervacija_id,
                   'Nova ponuda za rezervacija',
                   CONCAT('Predlozena cena: ', proceneta_cena,
                          ' denari. Vremetraenje: ',
                          proceneto_vremetraenje, ' minuti.'),
                   'PONUDA_REZERVACIJA'
            FROM promeneta
            """;

        return jdbcTemplate.update(
                sql, cena, vremetraenje, majstorId, rezervacijaId
        ) > 0;
    }

    public boolean odbijBaranje(Long rezervacijaId, Long majstorId) {

        String sql = """
            WITH promeneta AS (
                UPDATE project.rezervacii r
                SET status = 'ODBIENA'
                FROM project.ponudi_uslugi p
                WHERE r.ponuda_id = p.ponuda_id
                AND p.majstor_id = ?
                AND r.rezervacija_id = ?
                AND r.status = 'VO_ISCEKUVANJE'
                RETURNING r.rezervacija_id, r.klient_id
            )
            INSERT INTO project.izvestuvanja (
                primac_id,
                rezervacija_id,
                naslov,
                poraka,
                tip
            )
            SELECT klient_id,
                   rezervacija_id,
                   'Odbieno baranje',
                   'Majstorot go odbi baranjeto za rezervacija.',
                   'ODLUKA_REZERVACIJA'
            FROM promeneta
            """;

        return jdbcTemplate.update(sql, majstorId, rezervacijaId) > 0;
    }
}