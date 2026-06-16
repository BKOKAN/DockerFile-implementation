package VjezbaSpring2.vjezba2.repository;

import VjezbaSpring2.vjezba2.domain.Hardware;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Long> {

    Optional<Hardware> findBySifra(String sifra);
}