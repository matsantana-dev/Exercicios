/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import jakarta.servlet.ServletContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author prampero
 */
@WebServlet(urlPatterns = {"/Ler"})
public class Ler extends HttpServlet {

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
        request.setCharacterEncoding("UTF-8");//corrigir acentuação
        PrintWriter out = response.getWriter();//permite o uso do objeto out no catch

        ServletContext sessao = getServletContext(); //cria a sessão global
        String texto = "", linha;
        Object aux;
        String ip = request.getRemoteAddr();//captura o ip do usuário
        String usuario="";
        try {
            linha = request.getParameter("txtLinha");
             
            aux=sessao.getAttribute("usuario");
            if(aux==null){
                usuario=request.getParameter("txtUsuario");
                if((usuario==null) ||(usuario.trim().length()==0)){
                    throw new Exception("Não há usuário");
                }
                else{
                    sessao.setAttribute("usuario", usuario);
                }
            }
            else
                usuario=(String) aux;
            
            aux = sessao.getAttribute("texto");//captura o texto da sessão
            if (aux != null) {
                texto = (String) aux; //cast do objetc aux
            }
            if (linha != null) {
                //Proteção contra HTML Injection
                linha = linha.replace("&", "&amp;");
                linha = linha.replace("<", "&lt;");
                linha = linha.replace(">", "&gt;");
                texto = usuario+":"+ip+"->"+linha + "\n" + texto;
                sessao.setAttribute("texto", texto);//grava a variável texto na sessão
            }
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Ler</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Bate Papo </h1>");
            out.println("<form action='Ler' method='post'>");
            out.println("<textarea name=\"txtTexto\" cols=\"80\" rows=\"20\" readonly>\n" + texto
                    + "            </textarea>  \n"
                    + "            <br/>\n"
                    + "            MSG:<input type=\"text\" name=\"txtLinha\" size=\"72\" required />\n"
                    + "            <input type=\"submit\" name=\"b1\" value=\"Enviar\"/>\n"
                    + "        </form>");
            out.println("</body>");
            out.println("</html>");
        } catch (Exception ex) {
            //mostra mensagem de erro na página do usuário
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Ler - Erro </title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro: " + ex.getMessage() + "</h1>");
            out.println("</body>");
            out.println("</html>");
            System.err.println("Erro: " + ex.getMessage());//mostra o erro no servidor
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
