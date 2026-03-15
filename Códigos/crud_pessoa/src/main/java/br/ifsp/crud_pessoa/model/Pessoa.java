/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ifsp.crud_pessoa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author fcogu
 */
@Entity
@Table(name = "pessoa")
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
    @Column(name = "nome",nullable = false, length = 100)
    private String nome;
    @Column(name = "datanasc", columnDefinition = "DATE", nullable = false)
    private LocalDate datanasc;
    @Column(nullable = false)
    private Float altura;

    /**
     * @return the codigo
     */
    public Pessoa() {
    }
    public Pessoa(Integer codigo, String nome, LocalDate datanasc, Float altura) {
        this.codigo = codigo;
        this.nome = nome;
        this.datanasc = datanasc;
        this.altura = altura;
    }
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the datanasc
     */
    public LocalDate getDatanasc() {
        return datanasc;
    }

    /**
     * @param datanasc the datanasc to set
     */
    public void setDatanasc(LocalDate datanasc) {
        this.datanasc = datanasc;
    }

    /**
     * @return the altura
     */
    public Float getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(Float altura) {
        this.altura = altura;
    }
    
    public Integer getIdade() {
    return Period.between(datanasc, LocalDate.now()).getYears();
}
    public double getPesoIdeal() {
        return this.altura * this.altura * 25;
    }
}
