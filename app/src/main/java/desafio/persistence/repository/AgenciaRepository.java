package desafio.persistence.repository;

import desafio.persistence.domain.AgenciaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Spring JPA repository for Agencia entity. */
@Repository
public interface AgenciaRepository extends JpaRepository<AgenciaEntity, Integer> {
  List<AgenciaEntity> findAll();
}
