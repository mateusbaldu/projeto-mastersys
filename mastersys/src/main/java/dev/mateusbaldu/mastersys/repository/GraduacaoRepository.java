package dev.mateusbaldu.mastersys.repository;

import dev.mateusbaldu.mastersys.domain.Graduacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GraduacaoRepository extends JpaRepository<Graduacao, Long> {
}

