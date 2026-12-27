package mk.finki.citosarix.model;

import java.time.LocalDateTime;

public record Termin(
        Long rasporedId,
        LocalDateTime pochetok,
        LocalDateTime kraj
) {
}