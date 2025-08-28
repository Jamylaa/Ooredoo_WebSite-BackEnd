package tn.ooredoo.gestionforfait.service;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionforfait.model.Forfait;
import tn.ooredoo.gestionforfait.repository.ForfaitRepository;
import tn.ooredoo.gestionforfait.dto.forfaitDTO;
import java.util.List;

@Service
public class ForfaitService {
    private final ForfaitRepository forfaitRepository;

    public ForfaitService(ForfaitRepository forfaitRepository) {
        this.forfaitRepository = forfaitRepository;
    }

    public List<Forfait> findAll() { return forfaitRepository.findAll(); }
    public Forfait save(Forfait f) { return forfaitRepository.save(f); }
    public void delete(Long idForfait) { forfaitRepository.deleteById(idForfait); }
    public Forfait update(Long idForfait, Forfait f) {
        f.setIdForfait(idForfait);
        return forfaitRepository.save(f);
    }
    public Forfait findById(Long idForfait) { return forfaitRepository.findById(idForfait).orElse(null); }
}
