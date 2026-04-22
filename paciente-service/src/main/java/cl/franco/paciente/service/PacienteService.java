package cl.franco.paciente.service;

import cl.franco.paciente.dto.PacienteDTO;
import cl.franco.paciente.model.Paciente;
import cl.franco.paciente.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    
    @Transactional(readOnly = true)
    public List<PacienteDTO> getAllPacientes(){
        return pacienteRepository.findAll()
            .stream()
            .sorted((p1, p2) -> p1.getNombre().compareToIgnoreCase(p2.getNombre()))
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PacienteDTO getPacienteById(Long id){

        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException("Paciente no encontrado ese id: " + id));

        return convertToDTO(paciente);
    }

    @Transactional
    public PacienteDTO createPaciente(PacienteDTO dto){
        if (pacienteRepository.eexistsByDocumento(dto.getDocumento())){
            throw new IllegalArgumentException("Ya existe un paciente con ese documento: " + dto.getDocumento());
        }
        
        //Crear una nueva entidad Paciente con los datos del DTO
        Paciente paciente = new Paciente();
        paciente.setNombre(dto.getNombre());
        paciente.setDocumento(dto.getDocumento());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());

        //Guardar la entidad
        Paciente pacienteGuardado = pacienteRepository.save(paciente);

        //Reutilizar el metodo convertToDTO
        return convertToDTO(pacienteGuardado);
    }

    @Transactional
    public PacienteDTO updatePaciente(Long id, PacienteDTO dto){
        //busca el paciente existente
        Paciente pacienteExistente = pacienteRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException("Paciente no encontrado con ese id: " + id));
        
        //verifica si el nuevo documento ya existe en otro paciente
        if(
            !pacienteExistente.getDocumento().equals(dto.getDocumento())
            &&
            pacienteRepository.eexistsByDocumento(dto.getDocumento())){
                throw new IllegalArgumentException("Ya existe un paciente con ese documento: " + dto.getDocumento());
        }
        //Actualizar datos
            pacienteExistente.setNombre(dto.getNombre());
            pacienteExistente.setDocumento(dto.getDocumento());
            pacienteExistente.setFechaNacimiento(dto.getFechaNacimiento());
            
        //guardar los cambios
        Paciente pacienteActualizado = pacienteRepository.save(pacienteExistente);

        //retorna el DTO actualizado
        return convertToDTO(pacienteActualizado);
    }

    @Transactional
    public PacienteDTO deletePaciente(Long id){
        // Busca el paciente
        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException("Paciente no encontrado con ese id: " + id));

        //Eliminar
        pacienteRepository.delete(paciente);

        //Retornar el DTO del paciente eliminado(opcional)
        return convertToDTO(paciente);
    }


    private PacienteDTO convertToDTO(Paciente paciente){
        return new PacienteDTO(
            paciente.getNombre(),
            paciente.getDocumento(),
            paciente.getFechaNacimiento()
        );
    }
}
