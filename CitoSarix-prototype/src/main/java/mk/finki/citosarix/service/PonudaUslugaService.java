package mk.finki.citosarix.service;

import mk.finki.citosarix.model.PonudaUsluga;
import mk.finki.citosarix.repository.PonudaUslugaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PonudaUslugaService {

    private final PonudaUslugaRepository repository;

    public PonudaUslugaService(PonudaUslugaRepository repository) {
        this.repository = repository;
    }

    public List<PonudaUsluga> findAll(String search, String kategorija) {
        return repository.findAll(search, kategorija);
    }

    public List<String> findAllKategorii() {
        return repository.findAllKategorii();
    }
}