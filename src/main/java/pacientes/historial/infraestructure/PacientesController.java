package pacientes.historial.infraestructure;

import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pacientes.historial.domain.Model.DTO.PacienteDTO;
import pacientes.historial.domain.Model.Entity.PacienteEntity;
import pacientes.historial.domain.Repository.PacienteRepository;
import pacientes.historial.domain.Service.PacienteService;

import java.util.List;

@RestController
@RequestMapping("/historial")
@CrossOrigin(origins = "http://localhost:4200")
@Data
public class PacientesController {

    private final PacienteService pacienteService;

    @GetMapping
    public List<PacienteEntity> listarPacientes() {
        return pacienteService.listarPacientes();
    }

    @PostMapping
    public ResponseEntity<PacienteEntity> crearPaciente(@RequestBody PacienteDTO request) {
        return ResponseEntity.ok(pacienteService.crearPaciente(request));
    }

    @PutMapping("/{id}")
    public PacienteEntity editarPaciente(@PathVariable Long id, @RequestBody PacienteDTO request) {
        return pacienteService.editarPaciente(id, request);
    }
}
