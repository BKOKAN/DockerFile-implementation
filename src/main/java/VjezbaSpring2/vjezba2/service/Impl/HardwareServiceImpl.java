package VjezbaSpring2.vjezba2.service.Impl;

import VjezbaSpring2.vjezba2.domain.Hardware;
import VjezbaSpring2.vjezba2.dto.HardwareDTO;
import VjezbaSpring2.vjezba2.repository.SpringDataHardwareRepository;
import VjezbaSpring2.vjezba2.service.HardwareService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HardwareServiceImpl implements HardwareService {

    private final SpringDataHardwareRepository repository;

    public HardwareServiceImpl(SpringDataHardwareRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<HardwareDTO> getAllHardware() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public HardwareDTO addHardware(Hardware hardware) {
        Hardware saved = repository.save(hardware);
        return map(saved);
    }

    @Override
    public HardwareDTO getHardwareBySifra(String sifra) {
        return repository.findBySifra(sifra)
                .map(this::map)
                .orElse(null);
    }

    @Override
    public HardwareDTO findbyId(Long id) {
        return repository.findById(id)
                .map(this::map)
                .orElse(null);
    }

    @Override
    public HardwareDTO updateHardware(Long id, Hardware hardware) {
        if (!repository.existsById(id)) {
            return null;
        }

        hardware.setId(id);
        Hardware updated = repository.save(hardware);
        return map(updated);
    }

    @Override
    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private HardwareDTO map(Hardware h) {
        return new HardwareDTO(
                h.getNaziv(),
                h.getSifra(),
                h.getCijena(),
                h.getTip(),
                h.getId(),
                h.getKolicina()
        );
    }
}