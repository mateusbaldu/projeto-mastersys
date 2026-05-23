package dev.mateusbaldu.mastersys.repository;

import dev.mateusbaldu.mastersys.domain.FaturaMatricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaturaMatriculaRepository extends JpaRepository<FaturaMatricula, Long> {
}
