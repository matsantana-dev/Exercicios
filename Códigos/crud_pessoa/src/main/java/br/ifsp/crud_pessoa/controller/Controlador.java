/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ifsp.crud_pessoa.controller;

import br.ifsp.crud_pessoa.dto.PessoaDTO;
import br.ifsp.crud_pessoa.model.Pessoa;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author fcogu
 */
@Controller
public class Controlador {
    private final PessoaDAO dao;
    public Controlador(PessoaDAO dao) {
        this.dao = dao;
    }

    @GetMapping("/")
    public String getIndex(Model model) {
       // model.addAttribute("pessoaDTO", new PessoaDTO());
        model.addAttribute("pessoaDTO", new PessoaDTO(0,"",LocalDate.now(),0f));
        return ("primeira");
    }

    @PostMapping("/cad") // o requestParam chama b1, porque o botão chama b1 
    public String getDados(@ModelAttribute PessoaDTO dto, @RequestParam String b1, Model model) {

        Pessoa pessoa;
        List<Pessoa> lista;
        String botao = b1.trim().toLowerCase();
        try {
            switch (botao) {
                case "gravar":
                    pessoa = new Pessoa(null,dto.nome(),dto.datanasc(),dto.altura());
                    this.dao.gravar(pessoa);
                    model.addAttribute("msg", pessoa.getNome() + " salvo com sucesso.");
                    return ("mensagem");
                    //break;
                case "listar":
                    
                    lista = this.dao.listar();
                    model.addAttribute("lista", lista);
                    return ("mostrarTabela");
                   // break;
                case "remover":
                    this.dao.deletar(dto.codigo());
                    model.addAttribute("msg",dto.codigo()+ " removido com sucesso.");
                    return ("mensagem");
                    //break;
                case "alterar":
                    pessoa = new Pessoa(dto.codigo(),dto.nome(),dto.datanasc(),dto.altura());
                    this.dao.alterar(pessoa.getCodigo(),pessoa);
                    model.addAttribute("msg", pessoa.getNome() + " alterado com sucesso.");
                    return ("mensagem");
                   // break;
                case "buscar":
                lista = this.dao.listarPorNome(dto.nome());
                model.addAttribute("lista", lista);
                return ("ListarNome");
                default:
                    model.addAttribute("msg", "Evento não tratado.");
                    return ("mensagem");
                    //break;

            }
        } catch (Exception ex) {
            model.addAttribute("msg", ex.getMessage());
            return ("mensagem");
        }

    }
}
