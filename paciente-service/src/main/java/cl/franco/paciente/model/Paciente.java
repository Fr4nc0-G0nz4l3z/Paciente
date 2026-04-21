package cl.franco.paciente.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name= "pacientes")
@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no debe estar vacio.")
    @Size(min = 2, max = 100, message = "El nombre debe tener minimo 2 caracteres y maximo de 100.")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El documento no debe estar vacio.")
    @Pattern(regexp = "\\d{8,12}", message = "El documento debe tener un minimo de 8 digitos y un maximo de 12.")
    @Column(unique = true, nullable = false)
    private String documento;
    
    @Past(message = "La fecha de nacimiento debe ser pasada.")
    @NotNull(message = "La fecha de nacimiento es obligatoria.")
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
}
