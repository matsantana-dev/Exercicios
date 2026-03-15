/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author prampero
 */
public class Pessoa {

    private String nome;
    private int idade;

    //Construtor é o primeiro método a ser executado quando um objeto é 
    //instanciado da classe
    public Pessoa() {
        this.nome="Jacó";
        this.idade=88;
    }
    
    public String getNome() {
        return nome;
    }
//comentário

    /**
     * Este método altera o nome, validando com pelo menos 2 carateres
     *
     * @param nome é o nome da pessoa
     * @throws Exception erro gerado por nome pequeno
     */
    public void setNome(String nome) throws Exception {
        if (nome.trim().length() > 1) {
            this.nome = nome;
        } else {
            throw new Exception("Nome muito pequeno.");
        }

    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) throws Exception {
        if (idade > 0) {
            this.idade = idade;
        } else {
            throw new Exception("Idade inválida");
        }
    }
    
    //Método polimórfico -> faz a mesma coisa com tipo diferente
    public void setIdade(String i) throws Exception{
        this.setIdade(Integer.parseInt(i));
    }

}
