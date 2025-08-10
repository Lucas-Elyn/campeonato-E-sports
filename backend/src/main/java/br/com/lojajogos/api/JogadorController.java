package br.com.lojajogos.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/jogadores")
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    @GetMapping
    public List<Jogador> listarTodos(){
        return jogadorService.listarTodos();
    }

    @PostMapping
    public Jogador criar(@RequestBody Jogador jogador){
        //Pega o JSON do corpo da requisição
        return jogadorService.criarCliente(jogador);
    }

    @PutMapping("/{id}")
    public Jogador atualizar(@PathVariable Long id, @RequestBody Jogador jogadorAtualizado){
        return jogadorService.atualizarCliente(id, jogadorAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        //Retorna uma repsosta HTTP customizada
        jogadorService.deletarCliente(id);
        return ResponseEntity.noContent().build(); // Retorna um status 204
    }

    @GetMapping("/{id}")
    public Jogador buscarPorId(@PathVariable Long id){
        return jogadorService.buscarPorId(id);
    }
}