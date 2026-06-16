package VjezbaSpring2.vjezba2.repository;

import VjezbaSpring2.vjezba2.domain.HardwareType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataTypeRepository extends JpaRepository<HardwareType, Long> {
}