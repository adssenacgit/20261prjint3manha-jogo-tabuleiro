package br.com.senac.rpg.repository;

import br.com.senac.rpg.entity.Ameaca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AmeacaRepository extends JpaRepository<Ameaca, Integer> {
    List<Ameaca> findByStatusNot(Integer status);
    Optional<Ameaca> findByIdAndStatusNot(Integer id, Integer status);
}
