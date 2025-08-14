package br.fiap.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    //padrão fazer isso
    private final static String URL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl";
    private final static String USER = "rm557767";
    private final static String PASSWORD = "300805";


    //privando construtor
    private Conexao() {}

    //como chamar o construtor? deixando o método static:
    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        }catch (SQLException e) {
            System.out.println("Erro ao conectar no banco\n" + e);
        }
        return null;
        //função é gerenciar os drivers JDBC necessários para conectar uma aplicação Java a um banco de dados.
    }

}

