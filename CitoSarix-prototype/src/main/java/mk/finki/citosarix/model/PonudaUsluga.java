package mk.finki.citosarix.model;

import java.math.BigDecimal;

public record PonudaUsluga(
        Long ponudaId,
        String nazivUsluga,
        String kategorija,
        String imeMajstor,
        String prezimeMajstor,
        BigDecimal orientacionaCena,
        Integer procenetoVremetraenje,
        String opisPonuda,
        Long majstorId,
        String opisMajstor,
        Integer godiniIskustvo,
        String lokacijaRabotenje,
        BigDecimal prosecnaOcena
) {
}