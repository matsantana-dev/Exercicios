package model;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author prampero
 */
public class Pessoa {

    private int codigo;
    private String nome;
    private int idade;

    /**
     * @return the codigo
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     * @throws java.lang.Exception
     */
    public void setCodigo(int codigo) throws Exception {
        if (codigo > 0) {
            this.codigo = codigo;
        } else {
            throw new Exception("Código deve ser maior que zero.");
        }
    }

    public void setCodigo(String c) throws Exception {
        this.setCodigo(Integer.parseInt(c));
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     * @throws java.lang.Exception
     */
    public void setNome(String nome) throws Exception {
        if (nome.length() > 2) {
            this.nome = nome;
        } else {
            throw new Exception("Nome deve ter mais de 2 caracteres.");
        }

    }

    public int getIdade() {
        return idade;
    }
    
    public void setIdade(int idade) throws Exception {
        if (idade > 0) {
            this.idade = idade;
        } else {
            throw new Exception("Idade deve ser positiva.");
        }
    }
    
    public void setIdade(String i) throws Exception {
        this.setIdade(Integer.parseInt(i));
    }
}
