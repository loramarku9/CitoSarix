package mk.finki.citosarix.repository;

import mk.finki.citosarix.model.PonudaUsluga;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PonudaUslugaRepository {

    private final JdbcTemplate jdbcTemplate;

    public PonudaUslugaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<PonudaUsluga> findAll(String search, String kategorija) {

        String sql = """
            SELECT p.ponuda_id,
                   t.naziv AS usluga,
                   k.naziv AS kategorija,
                   u.ime,
                   u.prezime,
                   p.orientaciona_cena,
                   p.proceneto_vremetraenje,
                   p.opis_ponuda,
                   m.korisnik_id AS majstor_id,
                   m.opis AS opis_majstor,
                   m.godini_iskustvo,
                   m.lokacija_rabotenje,
                   (SELECT ROUND(AVG(r.ocena), 2)
                    FROM project.recenzii_uslugi r
                    WHERE r.ocenet_id = m.korisnik_id
                   ) AS prosecna_ocena
            FROM project.ponudi_uslugi p
            JOIN project.tipovi_uslugi t
                ON p.tip_usluga_id = t.tip_usluga_id
            JOIN project.kategorii_uslugi k
                ON t.kategorija_id = k.kategorija_id
            JOIN project.majstori m
                ON p.majstor_id = m.korisnik_id
            JOIN project.korisnici u
                ON m.korisnik_id = u.korisnik_id
            WHERE p.aktivna = TRUE
            AND t.naziv ILIKE ?
            AND (? = '' OR k.naziv = ?)
            ORDER BY t.naziv
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new PonudaUsluga(
                                rs.getLong("ponuda_id"),
                                rs.getString("usluga"),
                                rs.getString("kategorija"),
                                rs.getString("ime"),
                                rs.getString("prezime"),
                                rs.getBigDecimal("orientaciona_cena"),
                                rs.getInt("proceneto_vremetraenje"),
                                rs.getString("opis_ponuda"),
                                rs.getLong("majstor_id"),
                                rs.getString("opis_majstor"),
                                rs.getInt("godini_iskustvo"),
                                rs.getString("lokacija_rabotenje"),
                                rs.getBigDecimal("prosecna_ocena")
                        ),
                "%" + search + "%",
                kategorija,
                kategorija
        );
    }

    public List<String> findAllKategorii() {

        String sql = """
            SELECT naziv
            FROM project.kategorii_uslugi
            ORDER BY naziv
            """;

        return jdbcTemplate.queryForList(sql, String.class);
    }
}