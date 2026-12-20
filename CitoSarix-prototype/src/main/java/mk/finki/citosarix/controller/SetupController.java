package mk.finki.citosarix.controller;

import mk.finki.citosarix.repository.DatabaseConnectionRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SetupController {
    private final DatabaseConnectionRepository repository;

    public SetupController(DatabaseConnectionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/setup/database")
    public String database(Model model) {
        boolean connected;
        try {
            connected = repository.isConnected();
        } catch (DataAccessException ex) {
            connected = false;
        }
        model.addAttribute("connected", connected);
        return "database";
    }
}
