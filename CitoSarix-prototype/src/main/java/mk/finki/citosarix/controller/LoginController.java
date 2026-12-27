package mk.finki.citosarix.controller;

import mk.finki.citosarix.model.NajavenKorisnik;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(
            @AuthenticationPrincipal NajavenKorisnik korisnik) {

        if (korisnik != null) {
            return "redirect:/";
        }

        return "login";
    }
}