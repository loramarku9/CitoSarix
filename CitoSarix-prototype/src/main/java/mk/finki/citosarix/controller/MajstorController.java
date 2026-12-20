package mk.finki.citosarix.controller;

import mk.finki.citosarix.service.RezervacijaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class MajstorController {

    private final RezervacijaService service;

//    ova mi e priveremeno za testiranje
    private static final Long MAJSTOR_ID = 1L;

    public MajstorController(RezervacijaService service) {
        this.service = service;
    }

    @GetMapping("/majstor/baranja")
    public String prikaziBaranja(Model model) {

        model.addAttribute("baranja", service.findBaranja(MAJSTOR_ID));

        return "baranja";
    }

    @PostMapping("/majstor/baranja/{id}/ponuda")
    public String predloziPonuda(
            @PathVariable("id") Long id,
            @RequestParam("cena") BigDecimal cena,
            @RequestParam("vremetraenje") Integer vremetraenje,
            RedirectAttributes redirectAttributes) {

        boolean uspesno = service.predloziPonuda(
                id, MAJSTOR_ID, cena, vremetraenje
        );

        if (uspesno) {
            redirectAttributes.addFlashAttribute(
                    "success", "Понудата е успешно испратена до клиентот."
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "error", "Понудата не може да биде испратена."
            );
        }

        return "redirect:/majstor/baranja";
    }

    @PostMapping("/majstor/baranja/{id}/odbij")
    public String odbijBaranje(
            @PathVariable("id") Long id,
            RedirectAttributes redirectAttributes) {

        boolean uspesno = service.odbijBaranje(id, MAJSTOR_ID);

        if (uspesno) {
            redirectAttributes.addFlashAttribute(
                    "success", "Барањето е успешно одбиено."
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "error", "Барањето не може да биде одбиено."
            );
        }

        return "redirect:/majstor/baranja";
    }
}