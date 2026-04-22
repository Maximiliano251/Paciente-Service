package cl.nicolas.paciente.service;

import cl.nicolas.paciente.dto.PacienteDTO;
import cl.nicolas.paciente.model.Paciente;
import cl.nicolas.paciente.repository.PacienteRepository;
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
            .sorted((p1 , p2) -> p1.getNombre().compareToIgnoreCase(p2.getNombre()))
            .map(this::convertToDTO) // Convertir Paciente a PacienteDTO
            .collect(Collectors.toList());
    }

    @Transactional()
    public PacienteDTO getPacienteById(Long id){
        
        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con ese id: " + id));

        return convertToDTO(paciente);
    }

    @Transactional
    public PacienteDTO createPacietne(PacienteDTO dto){
        if(pacienteRepository.existsByDocumento(dto.getDocumento())){
            throw new IllegalArgumentException("Ya existe un paciente con ese documento: " + dto.getDocumento());
        }
        // Crear una nueva entidad Paciente con los datos del DTO

        // Crear una nueva entidad Paciente con los datos del DTO
        Paciente paciente = new Paciente();
        paciente.setNombre(dto.getNombre());
        paciente.setDocumento(dto.getDocumento());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());

        // Guardar la entidad
        Paciente pacienteGuardado = pacienteRepository.save(paciente);

        // Reutilizar tu metodo convetToDTO
        return convertToDTO(pacienteGuardado); 
    }

    @Transactional
    public PacienteDTO updatePaciente(Long id, PacienteDTO dto){
        // Buscar el paciente existente
        Paciente pacienteExistente = pacienteRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con ese id: " + id));

        // Verificar si el nuevo documento ya existe en otro paciente (diferente al que estamos actualizando)
        if(
            !pacienteExistente.getDocumento().equals(dto.getDocumento())
            &&
            pacienteRepository.existsByDocumento("Ya existe un paciente con ese documento: " + dto.getDocumento())){
                throw new IllegalArgumentException("Ya existe un paciente con ese documento: " + dto.getDocumento());
            }

        // Actualziar los datos
        pacienteExistente.setNombre(dto.getNombre());
        pacienteExistente.setDocumento(dto.getDocumento());
        pacienteExistente.setFechaNacimiento(dto.getFechaNacimiento());

        // Guardar los cambios
        Paciente pacienteActualziado = pacienteRepository.save(pacienteExistente);

        // Retornar el DTO actualizado
        return convertToDTO(pacienteActualziado);
    }

    @Transactional
    public PacienteDTO deletePaciente(Long id){
        // Buscar el paciente
        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con ese id: " + id));

        // Eliminar
        pacienteRepository.delete(paciente);

        // Retornar el DTO del paciente eliminado (opcional)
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
