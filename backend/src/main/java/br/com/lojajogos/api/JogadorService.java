package br.com.lojajogos.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class JogadorService {
    @Autowired
    private JogadorRepository jogadorRepository;

    public List<Jogador> listarTodos(){
        return jogadorRepository.findAll();
        //Usa o metodo pronto do JpaRepository para buscar todos os registros.
    }

    public Jogador criarCliente(Jogador jogador){
        return jogadorRepository.save(jogador);
    }

    public Jogador atualizarCliente(Long id, Jogador jogadorAtualizado){
        Jogador jogadorExistente = jogadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o Id: " + id));

        //Atualiza os campos do cliente existente com os dados do novo cliente
        jogadorExistente.setNome(jogadorAtualizado.getNome());
        jogadorExistente.setEmail(jogadorAtualizado.getEmail());
        jogadorExistente.setTelefone(jogadorAtualizado.getTelefone());
        jogadorExistente.setNomeInvocador(jogadorAtualizado.getNomeInvocador());

        return jogadorRepository.save(jogadorExistente);
    }

    public void deletarCliente(Long id){
        jogadorRepository.deleteById(id);
    }

    public Jogador buscarPorId(Long id) {
        return jogadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o Id: " + id));
    }
}
