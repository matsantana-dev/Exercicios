/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.Statement;
import model.Banco;
import model.Pessoa;
import java.sql.ResultSet;

/**
 *
 * @author prampero
 */
public class PessoaDAO implements IPadraoBanco<Pessoa> {

    @Override
    public int incluir(Pessoa obj) throws Exception {
        Banco bb;
        int qtde = 0;
        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Insert into pessoa(nome, idade) values(?, ?)");
            bb.comando.setString(1, obj.getNome());
            bb.comando.setInt(2, obj.getIdade());
            qtde = bb.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao incluir no banco: " + ex.getMessage());
        }
    }

    public void incluirGetCodigo(Pessoa obj) throws Exception {
        Banco bb;
        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Insert into pessoa(nome, idade) values (?, ?)", Statement.RETURN_GENERATED_KEYS);
            bb.comando.setString(1, obj.getNome());
            bb.comando.setInt(2, obj.getIdade());
            bb.comando.execute();
            bb.tabela = bb.comando.getGeneratedKeys();
            if (bb.tabela.next()) { // Pega o primeiro cursor "linha"
                obj.setCodigo(bb.tabela.getInt(1));
                bb.tabela.close();
            } else {
                throw new Exception(" Erro ao capturar Cliente cadastrado.");
            }
            Banco.conexao.close();

        } catch (Exception ex) {
            throw new Exception(" Erro ao incluirGetCodigo Cliente: " + ex.getMessage());
        }
    }

    public void incluirGetCodigo2(Pessoa obj) throws Exception {
        Banco bb;
        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Insert into pessoa(codigo,nome,idade) "
                    + "VALUES (DEFAULT,?,?) RETURNING codigo");
            bb.comando.setString(1, obj.getNome());
            bb.comando.setInt(2, obj.getIdade());
            bb.tabela = bb.comando.executeQuery();
            Banco.conexao.close();
            bb.tabela.next();
            //Pega o código gerado pelo banco e o coloca no cliente
            obj.setCodigo(bb.tabela.getInt("codigo"));
        } catch (Exception ex) {
            throw new Exception("Erro ao incluirGetCodigo2: " + ex.getMessage());
        }
    }

    @Override
    public int alterar(Pessoa obj) throws Exception {
        Banco bb;
        int qtde = 0;
        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Update pessoa set nome=?, idade=? where codigo = ?");
            bb.comando.setString(1, obj.getNome());
            bb.comando.setInt(2, obj.getIdade());
            bb.comando.setInt(3, obj.getCodigo());
            qtde = bb.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar o banco: " + ex.getMessage());
        }

    }

    @Override
    public ResultSet listar() throws Exception {
        Banco bb;

        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Select codigo,idade,nome from pessoa");
            //    bb.comando.setString(1, nome);
            bb.tabela = bb.comando.executeQuery();
            Banco.conexao.close();
            return (bb.tabela);
        } catch (Exception ex) {
            throw new Exception("Erro ao consultar o banco: " + ex.getMessage());
        }

    }

    @Override
    public int remover(int codigo) throws Exception {
        Banco bb;
        int qtde = 0;
        try {
            bb = new Banco();
            bb.comando = Banco.conexao.prepareStatement("Delete from pessoa where codigo = ?");
            bb.comando.setInt(1, codigo);
            qtde = bb.comando.executeUpdate();
            Banco.conexao.close();
            return (qtde);
        } catch (Exception ex) {
            throw new Exception("Erro ao remover no banco: " + ex.getMessage());
        }
    }

    @Override
    public Pessoa GetCodigo(int codigo) throws Exception {
    Banco bb;
    Pessoa obj = null;
    try {
        bb = new Banco();
        bb.comando= Banco.conexao.prepareStatement("Select from Pessoa where codigo=?");
        bb.comando.setInt(1, codigo);
        bb.tabela = bb.comando.executeQuery();
        if(bb.tabela.next()) {
            obj = new Pessoa();
            obj.setCodigo(bb.tabela.getInt(1));
            obj.setNome(bb.tabela.getString(2));
            obj.setIdade(bb.tabela.getInt(3));
            bb.tabela.close();
        }
        Banco.conexao.close();
        return(obj);
    } catch(Exception ex) {
        throw new Exception("Erro no PessoaDAO.getCodigo(): " + ex.getMessage());
        }
    }
}