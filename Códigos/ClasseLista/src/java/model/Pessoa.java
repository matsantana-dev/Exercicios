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
    // O /** é javadoc, utilizado para gerar documentação do projeto
    /**
     * Construtor da classe Pessoa 
     * Inicializa os atributos.
     */
    public Pessoa(){
        this.nome="Prampero";
        this.idade=197;       
    }
/**
 * Esse é o javadoc
 * @return 
 */
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws Exception {
        if(nome.length()>=2)
            this.nome = nome;
        else
            throw new Exception("Nome muito pequeno.");//dispara uma exceção
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) throws Exception{
        if(idade>0)
            this.idade = idade;
        else
            throw new Exception("Idade inválida.");
    }
    //Método polimórfico
    public void setIdade(String i) throws Exception{
        this.setIdade(Integer.parseInt(i));
        
    }
    
}
