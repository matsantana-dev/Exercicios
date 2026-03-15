/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author prampero
 */
public class Lista {
    //atributo static é criado junto com o carregamento do projeto
    // e é único para todos os objetos da classe
    public static ArrayList<Pessoa> itens;
    
    //construtor static
    static{
        itens= new ArrayList<>(); //instancia a lista
    }
}
