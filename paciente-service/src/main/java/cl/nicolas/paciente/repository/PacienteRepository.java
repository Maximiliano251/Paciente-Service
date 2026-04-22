package cl.nicolas.paciente.repository;

import cl.nicolas.paciente.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente,Long>{
    Optional<Paciente> findByDocumento(String documento);
    boolean existsByDocumento(String documento);
    int countByDocumento(String documento);
}
