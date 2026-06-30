package br.com.senac.rpg.repository;

import br.com.senac.rpg.entity.Habilidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HabilidadeRepository extends JpaRepository<Habilidade, Integer> {
    List<Habilidade> findByStatusNot(Integer status);
    Optional<Habilidade> findByIdAndStatusNot(Integer id, Integer status);
}
