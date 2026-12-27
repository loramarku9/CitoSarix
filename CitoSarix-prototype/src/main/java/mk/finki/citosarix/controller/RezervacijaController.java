package mk.finki.citosarix.controller;

import mk.finki.citosarix.service.RezervacijaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import mk.finki.citosarix.model.NajavenKorisnik;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.time.LocalDate;

@Controller
public class RezervacijaController {

    private final RezervacijaService service;

    public RezervacijaController(RezervacijaService service) {
        this.service = service;
    }

    @GetMapping("/rezervacija/{ponudaId}")
    public String prikaziRezervacija(
            @PathVariable("ponudaId") Long ponudaId,
            @RequestParam(name = "datum", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate datum,
            Model model) {

        if (datum == null) {
            datum = LocalDate.now();
        }

        model.addAttribute("ponudaId", ponudaId);
        model.addAttribute("datum", datum);
        model.addAttribute("denes", LocalDate.now());
        model.addAttribute("termini",
                service.findSlobodniTermini(ponudaId, datum));

        return "rezervacija";
    }

    @PostMapping("/rezervacija/{ponudaId}")
    public String podnesiRezervacija(
            @PathVariable("ponudaId") Long ponudaId,
            @RequestParam("termin") String termin,
            @RequestParam("datum") String datum,
            @RequestParam("ulica") String ulica,
            @RequestParam("broj") String broj,
            @RequestParam("grad") String grad,
            @RequestParam(name = "opisProblem", defaultValue = "") String opisProblem,
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            RedirectAttributes redirectAttributes) {

        Long klientId = korisnik.getId();

        try {
            String[] delovi = termin.split(";", 2);

            if (delovi.length != 2) {
                throw new IllegalArgumentException("Invalid time slot");
            }

            Long rasporedId = Long.valueOf(delovi[0]);
            LocalDateTime pochetok = LocalDateTime.parse(delovi[1]);

            Long rezervacijaId = service.kreirajRezervacija(
                    klientId,
                    ponudaId,
                    rasporedId,
                    pochetok,
                    opisProblem,
                    ulica,
                    broj,
                    grad
            );

            if (rezervacijaId != null) {
                redirectAttributes.addFlashAttribute(
                        "success",
                        "Барањето е успешно испратено! Број на резервација: "
                                + rezervacijaId
                );
            } else {
                redirectAttributes.addFlashAttribute(
                        "error",
                        "Терминот не е достапен или внесените податоци не се валидни."
                );
            }

        } catch (IllegalArgumentException | DateTimeParseException ex) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "Избраниот термин не е валиден."
            );
        }

        redirectAttributes.addAttribute("datum", datum);

        return "redirect:/rezervacija/" + ponudaId;
    }
}