package mk.finki.citosarix.controller;

import mk.finki.citosarix.model.NajavenKorisnik;
import mk.finki.citosarix.service.RezervacijaService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class MajstorController {

    private final RezervacijaService service;

    public MajstorController(RezervacijaService service) {
        this.service = service;
    }

    @GetMapping("/majstor/baranja")
    public String prikaziBaranja(
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            Model model) {

        model.addAttribute(
                "baranja",
                service.findBaranja(korisnik.getId())
        );

        return "baranja";
    }

    @PostMapping("/majstor/baranja/{id}/ponuda")
    public String predloziPonuda(
            @PathVariable("id") Long id,
            @RequestParam("cena") BigDecimal cena,
            @RequestParam("vremetraenje") Integer vremetraenje,
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            RedirectAttributes redirectAttributes) {

        boolean uspesno = service.predloziPonuda(
                id,
                korisnik.getId(),
                cena,
                vremetraenje
        );

        if (uspesno) {

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Понудата е успешно испратена до клиентот."
            );

        } else {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Понудата не може да биде испратена."
            );
        }

        return "redirect:/majstor/baranja";
    }

    @PostMapping("/majstor/baranja/{id}/odbij")
    public String odbijBaranje(
            @PathVariable("id") Long id,
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            RedirectAttributes redirectAttributes) {

        boolean uspesno = service.odbijBaranje(
                id,
                korisnik.getId()
        );

        if (uspesno) {

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Барањето е успешно одбиено."
            );

        } else {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Барањето не може да биде одбиено."
            );
        }

        return "redirect:/majstor/baranja";
    }
}