package gestCltient.backEnd.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.model.Appareil;
import gestCltient.backEnd.repository.AppareilRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AppareilService {

    @Autowired
    private AppareilRepository appareilRepository;

    public List<Appareil> findAll() {
        return appareilRepository.findAll();
    }

    public Optional<Appareil> findById(Long id) {
        return appareilRepository.findById(id);
    }

    public Appareil save(Appareil appareil) {
        return appareilRepository.save(appareil);
    }

    public void deleteById(Long id) {
        appareilRepository.deleteById(id);
    }
}
