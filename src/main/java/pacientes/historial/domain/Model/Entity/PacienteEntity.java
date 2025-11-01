package pacientes.historial.domain.Model.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_paciente", nullable = false)
    private String nombrePaciente;

    private Integer edad;

    private String historial;

    @Column(name = "tratamiento_recomendado")
    private String tratamientoRecomendado;

    @Column(name = "tratamiento_futuro")
    private String tratamientoFuturo;

    @Column(name = "fecha_registro")
    private Date fechaRegistro;

}
