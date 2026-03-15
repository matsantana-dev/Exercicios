/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ifsp.crud_pessoa.controller;

import br.ifsp.crud_pessoa.model.Pessoa;
import br.ifsp.crud_pessoa.repository.PessoaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author aluno
 */
@Service
public class PessoaDAO {
    private final PessoaRepository repository;
    public PessoaDAO(PessoaRepository repository) {
        this.repository = repository;
    }
    
    public void gravar(Pessoa pessoa){
        this.repository.save(pessoa);
    }
    public Pessoa alterar(Integer codigo, Pessoa pessoa) {
        Pessoa existente = repository.findById(codigo).orElseThrow();
        existente.setAltura(pessoa.getAltura());
        existente.setNome(pessoa.getNome());
        existente.setDatanasc(pessoa.getDatanasc());
        return repository.save(existente);
    }

    public void deletar(Integer codigo) {
        this.repository.deleteById(codigo);
    }
    
    public List<Pessoa> listar() {
        return this.repository.findAll();
    }
    
    public List<Pessoa> listarPorNome(String nome) {
    return repository.findByNomeContainingIgnoreCase(nome);
}
}
