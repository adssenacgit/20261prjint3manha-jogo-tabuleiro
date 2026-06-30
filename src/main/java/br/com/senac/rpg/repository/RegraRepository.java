package br.com.senac.rpg.repository;

import br.com.senac.rpg.entity.Regra;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegraRepository extends JpaRepository<Regra, Integer> {
    List<Regra> findByStatusNot(Integer status);
    Optional<Regra> findByIdAndStatusNot(Integer id, Integer status);
}
