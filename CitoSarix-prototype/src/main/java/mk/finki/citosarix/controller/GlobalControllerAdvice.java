package mk.finki.citosarix.controller;

import mk.finki.citosarix.model.NajavenKorisnik;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute
    public void dodadiKorisnik(
            @AuthenticationPrincipal NajavenKorisnik korisnik,
            Model model) {

        model.addAttribute("najavenKorisnik", korisnik);

        boolean isKlient = korisnik != null &&
                korisnik.getAuthorities().stream()
                        .anyMatch(role ->
                                role.getAuthority().equals("ROLE_KLIENT"));

        boolean isMajstor = korisnik != null &&
                korisnik.getAuthorities().stream()
                        .anyMatch(role ->
                                role.getAuthority().equals("ROLE_MAJSTOR"));

        model.addAttribute("isKlient", isKlient);
        model.addAttribute("isMajstor", isMajstor);
    }
}