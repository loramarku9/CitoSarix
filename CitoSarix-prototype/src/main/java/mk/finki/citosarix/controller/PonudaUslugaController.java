package mk.finki.citosarix.controller;

import mk.finki.citosarix.service.PonudaUslugaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PonudaUslugaController {

    private final PonudaUslugaService service;

    public PonudaUslugaController(PonudaUslugaService service) {
        this.service = service;
    }

    @GetMapping("/uslugi")
    public String prikaziUslugi(Model model) {

        model.addAttribute("ponudi", service.findAll());

        return "uslugi";
    }
}