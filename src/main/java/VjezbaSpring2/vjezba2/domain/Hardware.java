package VjezbaSpring2.vjezba2.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "hardware")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hardware {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sifra;
    private String naziv;
    private BigDecimal cijena;
    private Integer kolicina;

    @ManyToOne
    @JoinColumn(name = "hardware_type_id")
    private HardwareType tip;
}