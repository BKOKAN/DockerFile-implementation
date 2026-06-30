package VjezbaSpring2.vjezba2.dto;

import VjezbaSpring2.vjezba2.domain.HardwareType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HardwareDTO {

    @NotBlank(message = "Naziv nemoze biti prazan")
    private String naziv;

    @NotBlank(message = "Sifra nemoze biti prazna")
    private String sifra;

    @PositiveOrZero(message = "Cijena mora biti pozitivna")
    private BigDecimal cijena;

    @NotNull
    private HardwareType tip;

    @PositiveOrZero(message = "Id mora biti pozitivan")
    private Long id;

    @PositiveOrZero(message = "Kolicina mora biti pozitivna")
    private int kolicina;
}