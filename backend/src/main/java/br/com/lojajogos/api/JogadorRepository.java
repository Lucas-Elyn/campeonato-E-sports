package br.com.lojajogos.api;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JogadorRepository extends JpaRepository<Jogador, Long>{
    //Jparepository, métodos prontos para interagir com o banco, save,find,findall,delete etc.
}
