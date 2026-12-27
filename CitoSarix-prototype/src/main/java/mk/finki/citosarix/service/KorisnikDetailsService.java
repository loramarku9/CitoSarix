package mk.finki.citosarix.service;

import mk.finki.citosarix.model.NajavenKorisnik;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KorisnikDetailsService implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    public KorisnikDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {

        String sql = """
                SELECT k.korisnik_id,
                       k.ime,
                       k.prezime,
                       k.email,
                       k.lozinka,
                       c.korisnik_id IS NOT NULL AS klient,
                       m.korisnik_id IS NOT NULL AS majstor
                FROM project.korisnici k
                LEFT JOIN project.klienti c
                    ON k.korisnik_id = c.korisnik_id
                LEFT JOIN project.majstori m
                    ON k.korisnik_id = m.korisnik_id
                WHERE k.email = ?
                """;

        List<NajavenKorisnik> korisnici = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    List<SimpleGrantedAuthority> roles =
                            new ArrayList<>();

                    if (rs.getBoolean("klient")) {
                        roles.add(new SimpleGrantedAuthority("ROLE_KLIENT"));
                    }

                    if (rs.getBoolean("majstor")) {
                        roles.add(new SimpleGrantedAuthority("ROLE_MAJSTOR"));
                    }

                    if (roles.isEmpty()) {
                        throw new UsernameNotFoundException(
                                "Unsupported user role"
                        );
                    }

                    return new NajavenKorisnik(
                            rs.getLong("korisnik_id"),
                            rs.getString("ime"),
                            rs.getString("prezime"),
                            rs.getString("email"),
                            rs.getString("lozinka"),
                            roles
                    );
                },
                email
        );

        if (korisnici.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }

        return korisnici.getFirst();
    }
}