package br.com.lojajogos.api;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "jogadores")
@Data
@EqualsAndHashCode(of = "id")

public class Jogador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // o JPA define como a chave será gerada.
    // IDENTIFY é para o banco de dados controlar o auto ingremento

    private Long id;
    private String nome;
    private String nomeInvocador;
    private String email;
    private String telefone;

}
