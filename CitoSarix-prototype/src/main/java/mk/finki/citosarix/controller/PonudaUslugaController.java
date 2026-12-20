package mk.finki.citosarix.controller;

import mk.finki.citosarix.service.PonudaUslugaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PonudaUslugaController {

    private final PonudaUslugaService service;

    public PonudaUslugaController(PonudaUslugaService service) {
        this.service = service;
    }

    @GetMapping("/uslugi")
    public String prikaziUslugi(
            @RequestParam(name = "search", defaultValue = "") String search,
            @RequestParam(name = "kategorija", defaultValue = "") String kategorija,
            Model model) {

        model.addAttribute("ponudi", service.findAll(search, kategorija));
        model.addAttribute("kategorii", service.findAllKategorii());
        model.addAttribute("search", search);
        model.addAttribute("izbranaKategorija", kategorija);

        return "uslugi";
    }
}