package br.com.cotiinformatica.api_clientes.repositories;

import br.com.cotiinformatica.api_clientes.entities.Cliente;
import br.com.cotiinformatica.api_clientes.factories.ConnectionFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClienteRepository {

    /*
        Método para receber um objeto do tipo Cliente (entidade)
        e inserir os seus dados na tabela de clientes do PostgreSQL
     */
    public void inserir(Cliente cliente) throws Exception {

        var factory = new ConnectionFactory();

        //Abrindo conexão com o banco de dados
        try (var connection = factory.createConnection()) {
            //Escrevendo o comando SQL (query) que será executado no banco
            var sql = """
                    insert into clientes(id, nome, email, cpf, telefone)
                    values(?,?,?,?,?)
                """;

            //Executando o comado SQL no banco de dados e passar os parametros
            var statement = connection.prepareStatement(sql);
            statement.setObject(1, cliente.getId());
            statement.setString(2, cliente.getNome());
            statement.setString(3, cliente.getEmail());
            statement.setString(4, cliente.getCpf());
            statement.setString(5, cliente.getTelefone());
            statement.execute();
        }
    }

    /*
        Método para atualizar os dados do cliente no banco de dados
     */
    public boolean atualizar(Cliente cliente) throws Exception {

        var factory = new ConnectionFactory();

        //Abrindo conexão com o banco de dados
        try (var connection = factory.createConnection()) {

            var sql = """
                        update clientes set nome=?, email=?, cpf=?, telefone=?
                        where id=? 
                          and ativo = 1
                    """;

            var statement = connection.prepareStatement(sql);
            statement.setString(1, cliente.getNome());
            statement.setString(2, cliente.getEmail());
            statement.setString(3, cliente.getCpf());
            statement.setString(4, cliente.getTelefone());
            statement.setObject(5, cliente.getId());
            return statement.executeUpdate() > 0;
        }
    }

    /*
        Método para excluir um cliente no banco de dados
     */
    public boolean excluir(UUID id) throws Exception {

        var factory = new ConnectionFactory();

        try(var connection = factory.createConnection()) {

            var sql = """
                        update clientes set ativo = 0
                        where id=?
                          and ativo = 1
                    """;

            var statement = connection.prepareStatement(sql);
            statement.setObject(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    /*
        Método para consultar os clientes cadastrados no banco de dados
     */
    public List<Cliente> obterTodos() throws Exception {

        var factory = new ConnectionFactory();

        try (var connection = factory.createConnection()) {

            var sql = """
                        select id, nome, email, cpf, telefone
                        from clientes
                        where ativo = 1
                    """;

            var statement = connection.prepareStatement(sql);
            var result = statement.executeQuery();

            var lista = new ArrayList<Cliente>();

            while(result.next()) {
                var cliente = new Cliente();

                cliente.setId(UUID.fromString(result.getString("id")));
                cliente.setNome(result.getString("nome"));
                cliente.setEmail(result.getString("email"));
                cliente.setTelefone(result.getString("telefone"));
                cliente.setCpf(result.getString("cpf"));

                lista.add(cliente);
            }

            return lista;
        }
    }

    /*
        Método para consultar 1 cliente através do ID
     */
    public Cliente obterPorId(UUID id) throws Exception {

        var factory = new ConnectionFactory();

        try (var connection = factory.createConnection()) {

            var sql = """
                        select id, nome, email, cpf, telefone
                        from clientes
                        where id = ?
                          and ativo = 1
                    """;

            var statement = connection.prepareStatement(sql);
            statement.setObject(1, id);
            var result = statement.executeQuery();

            if(result.next()) {
                var cliente = new Cliente();

                cliente.setId(UUID.fromString(result.getString("id")));
                cliente.setNome(result.getString("nome"));
                cliente.setEmail(result.getString("email"));
                cliente.setTelefone(result.getString("telefone"));
                cliente.setCpf(result.getString("cpf"));

                return cliente;
            }
            else {
                return null;
            }
        }
    }

}
