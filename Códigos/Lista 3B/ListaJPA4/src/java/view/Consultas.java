/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.DAOJPA;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Redacao;

/**
 *
 * @author Mathias
 */
@WebServlet(name = "Consultas", urlPatterns = {"/Consultas"})
public class Consultas extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        DAOJPA dao;
        Double media;
        Double soma;
        Long qtde;
        
        try {
            dao = new DAOJPA();
            
            media = dao.mediaNota();
            soma = dao.somaNotas();
            qtde = dao.qtdeNotas();

            List<Redacao> maiores = dao.maiorNota();
            List<Redacao> menores = dao.menorNota();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Estatísticas das Redações</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Estatísticas das Redações</h1>");
            
            
            out.println("<p><strong>Média das Notas:</strong> " + media + "</p>");
            out.println("<p><strong>Soma das Notas:</strong> " + soma + "</p>");
            out.println("<p><strong>Quantidade de Notas:</strong> " + qtde + "</p>");

            out.println("<h2>Redações com a MAIOR nota</h2>");
            if (maiores != null && !maiores.isEmpty()) {
                out.println("<table>");
                out.println("<tr>");
                out.println("<th>Código</th>");
                out.println("<th>Título</th>");
                out.println("<th>Texto</th>");
                out.println("<th>Nota</th>");
                out.println("</tr>");
                for (Redacao r : maiores) {
                    out.println("<tr>");
                    out.println("<td>" + r.getCodigo() + "</td>");
                    out.println("<td>" + r.getTitulo() + "</td>");
                    out.println("<td>" + r.getTexto() + "</td>");
                    out.println("<td>" + r.getNota() + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            } else {
                out.println("<p>Nenhuma redação encontrada com maior nota.</p>");
            }

            out.println("<h2>Redações com a MENOR nota</h2>");
            if (menores != null && !menores.isEmpty()) {
                out.println("<table>");
                out.println("<tr><th>Código</th><th>Título</th><th>Texto</th><th>Nota</th></tr>");
                for (Redacao r : menores) {
                    out.println("<tr>");
                    out.println("<td>" + r.getCodigo() + "</td>");
                    out.println("<td>" + r.getTitulo() + "</td>");
                    out.println("<td>" + r.getTexto() + "</td>");
                    out.println("<td>" + r.getNota() + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            } else {
                out.println("<p>Nenhuma redação encontrada com menor nota.</p>");
            }

            out.println("</body>");
            out.println("</html>");

        } catch (Exception ex) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Erro - Servlet Estatísticas</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro nas Estatísticas: " + ex.getMessage() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet que mostra estatísticas das redações.";
    }
}
