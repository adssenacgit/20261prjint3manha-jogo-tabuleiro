package br.com.senac.rpg.repository;

import br.com.senac.rpg.entity.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonagemRepository extends JpaRepository<Personagem, Integer> {
    List<Personagem> findByStatusNot(Integer status);
    Optional<Personagem> findByIdAndStatusNot(Integer id, Integer status);
}
