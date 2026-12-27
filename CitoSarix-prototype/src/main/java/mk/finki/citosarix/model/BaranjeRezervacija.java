package mk.finki.citosarix.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record BaranjeRezervacija(
        Long rezervacijaId,
        String imeKlient,
        String prezimeKlient,
        String usluga,
        String opisProblem,
        String ulica,
        String broj,
        String grad,
        LocalDate datum,
        LocalTime vreme,
        Integer procenetoVremetraenje,
        BigDecimal orientacionaCena,
        BigDecimal procenetaCena,
        String status
) {
}