package com.example.soapproduct;

import org.springframework.context.annotation.Bean;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ProdutoDAO {

    public static Connection getConexao() throws SQLException {
        if (instancia == null || instancia.isClosed()) {
            try {
                Class.forName("org.postgresql.Driver");
                instancia = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("Conexão com PostgreSQL estabelecida.");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver PostgreSQL não encontrado.", e);
            }
        }
        return instancia;
    }

    public void adicionarProduto(){

    }

    public void lerProduto(){

    }

    public void atualizarProduto(){

    }
    public void excluirProduto(){

    }
}
