/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controller;
import java.sql.ResultSet;

/**
 *
 * @author prampero
 * @param <T>
 */
public interface IPadraoBanco<T> {

    /**
     * Inclui o objeto na respectiva tabela no banco de dados
     * @param obj objeto da classe que será incluída
     * @return quantidade de registros incluídos
     * @throws Exception erro de acesso ao banco ou sql
     */
    public int incluir(T obj) throws Exception;

    public int alterar(T obj) throws Exception;

    public int remover(int codigo) throws Exception;
    
    public ResultSet listar() throws Exception;
    
    public T GetCodigo(int codigo) throws Exception;
    
}
