package br.com.cotiinformatica.api_clientes.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    //Atributos
    private String host;
    private String user;
    private String pass;

    //Metodo para abrir conexão com o banco de dados
    public Connection createConnection() throws Exception {

        //Preenchendo os valores para conexão com o banco
        host = "jdbc:postgresql://ep-calm-sun-bnoucfse-pooler.c-10.us-east-2.aws.neon.tech:5432/neondb";
        user = "neondb_owner";
        pass = "npg_qtVdrPlaM4o6";

        //Abrindo e retornando uma conexão com o banco
        return DriverManager.getConnection(host, user, pass);
    }
}
