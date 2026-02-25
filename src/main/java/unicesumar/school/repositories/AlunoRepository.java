package unicesumar.school.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.school.models.AlunoModel;

public interface AlunoRepository extends JpaRepository<AlunoModel, Long> {
}
