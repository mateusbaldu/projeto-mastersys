package dev.mateusbaldu.mastersys.repository;

import dev.mateusbaldu.mastersys.domain.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
}

