package dev.mateusbaldu.mastersys.repository;

import dev.mateusbaldu.mastersys.domain.MatriculaModalide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaModalidadeRepository extends JpaRepository<MatriculaModalide, Long> {
}

