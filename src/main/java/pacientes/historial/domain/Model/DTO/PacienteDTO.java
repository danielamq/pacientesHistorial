package pacientes.historial.domain.Model.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class
PacienteDTO {

    private String nombrePaciente;
    private Integer edad;
    private String historial;
    private String tratamientoRecomendado;
    private String tratamientoFuturo;
    private Date fechaRegistro;
}
