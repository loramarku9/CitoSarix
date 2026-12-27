package mk.finki.citosarix.service;

import mk.finki.citosarix.model.Termin;
import mk.finki.citosarix.repository.RezervacijaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

import java.time.LocalDate;
import java.util.List;
import mk.finki.citosarix.model.BaranjeRezervacija;
import java.math.BigDecimal;
import mk.finki.citosarix.model.MojaRezervacija;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RezervacijaService {

    private final RezervacijaRepository repository;

    public RezervacijaService(RezervacijaRepository repository) {
        this.repository = repository;
    }

    public List<Termin> findSlobodniTermini(Long ponudaId, LocalDate datum) {
        return repository.findSlobodniTermini(ponudaId, datum);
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

        if (ulica.isBlank() || ulica.length() > 128
                || broj.isBlank() || broj.length() > 20
                || grad.isBlank() || grad.length() > 128
                || opisProblem.length() > 500) {
            return null;
        }

        boolean dostapen = repository
                .findSlobodniTermini(ponudaId, pochetok.toLocalDate())
                .stream()
                .anyMatch(t -> t.rasporedId().equals(rasporedId)
                        && t.pochetok().equals(pochetok));

        if (!dostapen) {
            return null;
        }

        return repository.kreirajRezervacija(
                klientId,
                ponudaId,
                rasporedId,
                pochetok,
                opisProblem,
                ulica,
                broj,
                grad
        );
    }

    public List<BaranjeRezervacija> findBaranja(Long majstorId) {
        return repository.findBaranja(majstorId);
    }

    public boolean predloziPonuda(
            Long rezervacijaId,
            Long majstorId,
            BigDecimal cena,
            Integer vremetraenje) {

        if (cena == null
                || cena.signum() < 0
                || cena.compareTo(new BigDecimal("9999999.99")) > 0
                || cena.stripTrailingZeros().scale() > 2
                || vremetraenje == null
                || vremetraenje <= 0) {

            return false;
        }

        return repository.predloziPonuda(
                rezervacijaId, majstorId, cena, vremetraenje
        );
    }

    public boolean odbijBaranje(Long rezervacijaId, Long majstorId) {
        return repository.odbijBaranje(rezervacijaId, majstorId);
    }
    public List<MojaRezervacija> findMojiRezervacii(Long klientId) {
        return repository.findMojiRezervacii(klientId);
    }
    @Transactional
    public String odlukaZaPonuda(
            Long rezervacijaId,
            Long klientId,
            boolean prifati) {

        return repository.odlukaZaPonuda(
                rezervacijaId,
                klientId,
                prifati
        );
    }
}