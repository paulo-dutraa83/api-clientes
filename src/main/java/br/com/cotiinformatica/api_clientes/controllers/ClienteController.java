package br.com.cotiinformatica.api_clientes.controllers;

import br.com.cotiinformatica.api_clientes.entities.Cliente;
import br.com.cotiinformatica.api_clientes.repositories.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @PostMapping
    public ResponseEntity<?> post(@RequestBody Map<String, String> dados) {

        //Instanciando a entidade Cliente
        var cliente = new Cliente();

        cliente.setId(UUID.randomUUID()); //gerando o ID do cliente
        cliente.setNome(dados.get("nome")); //capturando o nome enviado
        cliente.setEmail(dados.get("email")); //capturando o email enviado
        cliente.setCpf(dados.get("cpf")); //capturando o cpf enviado
        cliente.setTelefone(dados.get("telefone")); //capturando o telefone enviado

        try {
            var clienteRepository = new ClienteRepository();
            clienteRepository.inserir(cliente);

            //Retornar resposta de sucesso na API
            return ResponseEntity.ok("Cliente cadastrado com sucesso.");
        }
        catch(Exception e) {
            //Retornar um erro do servidor
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<?> put(@PathVariable UUID id, @RequestBody Map<String, String> dados) {

        var cliente = new Cliente();

        cliente.setId(id); //capturando o id do cliente enviado
        cliente.setNome(dados.get("nome")); //capturando o nome enviado
        cliente.setEmail(dados.get("email")); //capturando o email enviado
        cliente.setCpf(dados.get("cpf")); //capturando o cpf enviado
        cliente.setTelefone(dados.get("telefone")); //capturando o telefone enviado

        try {

            var clienteRepository = new ClienteRepository();
            if(clienteRepository.atualizar(cliente)) {
                //Retornar resposta de sucesso na API
                return ResponseEntity.ok("Cliente atualizado com sucesso.");
            }
            else {
                //Retornar resposta de erro na API
                return ResponseEntity.status(404).body("Cliente não encontrado para edição.");
            }
        }
        catch(Exception e) {
            //Retornar um erro do servidor
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {

        try {

            var clienteRepository = new ClienteRepository();
            if(clienteRepository.excluir(id)) {
                //Retornar resposta de sucesso na API
                return ResponseEntity.ok("Cliente excluido com sucesso.");
            }
            else {
                //Retornar resposta de erro na API
                return ResponseEntity.status(404).body("Cliente não encontrado para exclusão.");
            }
        }
        catch(Exception e) {
            //Retornar um erro do servidor
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAll() {

        try {

            var clienteRepository = new ClienteRepository();
            var clientes = clienteRepository.obterTodos();

            //Retornar sucesso junto com a lista de clientes
            return ResponseEntity.ok(clientes);
        }
        catch(Exception e) {
            //Retornar um erro do servidor
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {

        try {

            var clienteRepository = new ClienteRepository();
            var cliente = clienteRepository.obterPorId(id);

            //Retornar sucesso junto com o cliente
            return ResponseEntity.ok(cliente);
        }
        catch(Exception e) {
            //Retornar um erro do servidor
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
