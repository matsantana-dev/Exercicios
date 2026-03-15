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
    public static ArrayList<Pessoa> items;
    
    //Construtor static ->roda quando o projeto é
    //carregado
    static{
        items = new ArrayList<>();
    }
    
}
