package pacientes.historial.domain.Service;

import org.springframework.stereotype.Service;
import pacientes.historial.domain.Model.DTO.PacienteDTO;
import pacientes.historial.domain.Model.Entity.PacienteEntity;
import pacientes.historial.domain.Repository.PacienteRepository;

import java.util.Date;
import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteEntity crearPaciente(PacienteDTO pacienteDTO) {
        PacienteEntity nuevoPaciente = new PacienteEntity();
        nuevoPaciente.setNombrePaciente(pacienteDTO.getNombrePaciente());
        nuevoPaciente.setEdad(pacienteDTO.getEdad());
        nuevoPaciente.setHistorial(pacienteDTO.getHistorial());
        nuevoPaciente.setEdad(pacienteDTO.getEdad());
        nuevoPaciente.setTratamientoRecomendado(pacienteDTO.getTratamientoRecomendado());
        nuevoPaciente.setTratamientoFuturo(pacienteDTO.getTratamientoFuturo());
        nuevoPaciente.setFechaRegistro(new Date());
        return pacienteRepository.save(nuevoPaciente);
    }

    public PacienteEntity editarPaciente(Long id, PacienteDTO pacienteDTO) {
        PacienteEntity pacienteActualizar = pacienteRepository.findById(id.intValue())
                .orElseThrow(() -> new RuntimeException("Paciente con ID " + id + " no encontrado."));

        if (pacienteDTO.getNombrePaciente() != null)
            pacienteActualizar.setNombrePaciente(pacienteDTO.getNombrePaciente());

        if (pacienteDTO.getEdad() != null)
            pacienteActualizar.setEdad(pacienteDTO.getEdad());

        if (pacienteDTO.getHistorial() != null)
            pacienteActualizar.setHistorial(pacienteDTO.getHistorial());

        if (pacienteDTO.getTratamientoRecomendado() != null)
            pacienteActualizar.setTratamientoRecomendado(pacienteDTO.getTratamientoRecomendado());

        if (pacienteDTO.getTratamientoFuturo() != null)
            pacienteActualizar.setTratamientoFuturo(pacienteDTO.getTratamientoFuturo());

        return pacienteRepository.save(pacienteActualizar);
    }


    public List<PacienteEntity> listarPacientes() {
        return pacienteRepository.findAll();
    }
}
