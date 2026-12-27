package mk.finki.citosarix.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class NajavenKorisnik extends User {

    private final Long id;
    private final String ime;
    private final String prezime;

    public NajavenKorisnik(
            Long id,
            String ime,
            String prezime,
            String email,
            String lozinka,
            Collection<? extends GrantedAuthority> authorities) {

        super(email, lozinka, authorities);

        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
    }

    public Long getId() {
        return id;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }
}