/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ifsp.crud_pessoa.dto;

import java.time.LocalDate;

/**
 *
 * @author fcogu
 */
public record PessoaDTO (int codigo, String nome, LocalDate datanasc, Float altura){}
/*
public class AnimalDTO {
    private int codigo;
    private String nome;
    private LocalDate datanasc;
    private Float altura;

    public AnimalDTO() {
    }

    public AnimalDTO(int codigo, String nome, LocalDate datanasc, Float altura) {
        this.codigo = codigo;
        this.nome = nome;
        this.datanasc = datanasc;
        this.altura = altura;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDatanasc() {
        return datanasc;
    }

    public void setDatanasc(LocalDate datanasc) {
        this.datanasc = datanasc;
    }

    public Float getAltura() {
        return altura;
    }

    public void setAltura(Float altura) {
        this.altura = altura;
    }
    
}
*/