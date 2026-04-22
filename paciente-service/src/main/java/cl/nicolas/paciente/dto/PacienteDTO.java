package cl.nicolas.paciente.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PacienteDTO {
    private Long id;
    private String nombre;
    private String documento;
    private LocalDate fechaNacimiento;

    public PacienteDTO(String nombre,String documento,LocalDate fechaNacimiento){
        this.nombre = nombre;
        this.documento = documento;
        this.fechaNacimiento = fechaNacimiento;
    }
}
