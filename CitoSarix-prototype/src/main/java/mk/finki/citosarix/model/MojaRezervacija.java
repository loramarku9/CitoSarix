package mk.finki.citosarix.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record MojaRezervacija(
        Long rezervacijaId,
        String usluga,
        String majstor,
        LocalDate datum,
        LocalTime vreme,
        Integer vremetraenje,
        BigDecimal procenetaCena,
        BigDecimal konecnaCena,
        String status
) {
}