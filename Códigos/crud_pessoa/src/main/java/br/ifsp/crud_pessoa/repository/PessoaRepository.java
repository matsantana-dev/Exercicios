/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ifsp.crud_pessoa.repository;

import br.ifsp.crud_pessoa.model.Pessoa;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author fcogu
 */
public interface PessoaRepository extends JpaRepository<Pessoa, Integer>{
     List<Pessoa> findByNomeContainingIgnoreCase(String nome);
}
