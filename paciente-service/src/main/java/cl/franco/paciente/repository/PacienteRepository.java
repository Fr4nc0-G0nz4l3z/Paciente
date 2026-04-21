package cl.franco.paciente.repository;

import cl.franco.paciente.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository <Paciente, Long>{
    Optional<Paciente> findByDocumento(String documento);
    boolean eexistsByDocumento(String documento);
    int cocountByDocumento(String documento);
}
