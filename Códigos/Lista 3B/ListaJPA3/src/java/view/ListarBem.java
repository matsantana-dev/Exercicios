/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.*;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Pessoa;
import model.Bem;

/**
 *
 * @author Mathias
 */
@WebServlet(name = "ListarBem", urlPatterns = {"/ListarBem"})
public class ListarBem extends HttpServlet {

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
        request.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        DAOJPA dao;
        List<Pessoa> lista;
        List<Bem> listaBem;
        
        try  {
            dao = new DAOJPA();
            lista = dao.listarTodos();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ListarBem</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Código       Nome       Idade       Peso</h1>");
            for(Pessoa p : lista){
                out.println("<h1>" + p.getCodigo() + "&emsp;&emsp;" + p.getNome() + "&emsp;&emsp;" + p.getIdade() + "&emsp;&emsp;" + p.getPeso() + "</h1>");
                listaBem = p.getBemList();
                Double somaValores = 0.0;
                for(Bem b : listaBem) {
                    somaValores += b.getValor();
                    out.println("<h1>" + b.getDescr() + "&emsp;&emsp;|&emsp;&emsp;" + "R$ " + b.getValor() + "</h1>");
                }
                out.println("<h1><br/>Soma dos Bens: R$ " + somaValores + "</h1>");
                out.println("<h1>====================</h1>");
            }
            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception ex){
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ListarBem - Erro </title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro no ListarBem: " + ex.getMessage() + "</h1>");
            out.println("</body>");
            out.println("</html>");            
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
