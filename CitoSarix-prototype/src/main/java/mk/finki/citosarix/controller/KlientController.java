package mk.finki.citosarix.controller;

import mk.finki.citosarix.model.NajavenKorisnik;
import mk.finki.citosarix.service.RezervacijaService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class KlientController {

    private final RezervacijaService service;

    public KlientController(RezervacijaService service) {
        this.service = service;
    }

    @GetMapping("/klient/rezervacii")
    public String prikaziRezervacii(
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            Model model) {

        model.addAttribute(
                "rezervacii",
                service.findMojiRezervacii(korisnik.getId())
        );

        return "moi-rezervacii";
    }

    @PostMapping("/klient/rezervacii/{id}/prifati")
    public String prifatiPonuda(
            @PathVariable("id") Long id,
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            RedirectAttributes redirectAttributes) {

        String status = service.odlukaZaPonuda(
                id, korisnik.getId(), true
        );

        if ("POTVRDENA".equals(status)) {

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Понудата е прифатена. Резервацијата е потврдена!"
            );

        } else if ("TERMIN_NEDOSTAPEN".equals(status)) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Избраниот термин повеќе не е достапен."
            );

        } else {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Понудата не може да биде прифатена."
            );
        }

        return "redirect:/klient/rezervacii";
    }

    @PostMapping("/klient/rezervacii/{id}/odbij")
    public String odbijPonuda(
            @PathVariable("id") Long id,
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            RedirectAttributes redirectAttributes) {

        String status = service.odlukaZaPonuda(
                id, korisnik.getId(), false
        );

        if ("ODBIENA".equals(status)) {

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Понудата е успешно одбиена."
            );

        } else {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Понудата не може да биде одбиена."
            );
        }

        return "redirect:/klient/rezervacii";
    }
}