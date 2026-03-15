/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
/*
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
*/
/**
 *
 * @author prampero
 */
@WebServlet(urlPatterns = {"/Batepapo"})
public class Batepapo extends HttpServlet {

    /**
     * Processes requests for both HTTP
     * <code>GET</code> and
     * <code>POST</code> methods.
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
        Timestamp hoje = new Timestamp(System.currentTimeMillis());
        SimpleDateFormat dateF = new SimpleDateFormat("hh:mm:ss");
        String texto="";
        String linha;
        String ip = request.getRemoteAddr();
        ServletContext Dadoglobal = getServletContext(); // sessão global dos servlets
       
        try {

            if(request.getParameter("txtLinha")==null){
                linha="*";
            }
            else{
                linha=request.getParameter("txtLinha").trim();
                if(linha.isEmpty())
                    linha="*";
            }
            
        //Proteção contra HTML Injection no Nome
        linha = linha.replace("&","&amp;");
        linha = linha.replace("<", "&lt;");
        linha = linha.replace(">", "&gt;");
        
        if(!linha.equalsIgnoreCase("*"))
        {
            if(Dadoglobal.getAttribute("texto")!=null)
            {
             
                texto="("+ip+")"+dateF.format(hoje)+"-> "+linha+"\n"+Dadoglobal.getAttribute("texto");
            }
            else
            {
                texto="("+ip+")"+dateF.format(hoje)+"-> "+linha; 
            }
            Dadoglobal.setAttribute("texto",texto);            
        }
        else
            texto=(String)Dadoglobal.getAttribute("texto");
        
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Batepapo</title>"); 
            out.println("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>"); 
            out.println("<script language='JavaScript' type='text/javascript'>");
            out.println("var cont=0; function rele()");
            out.println("{");
            out.println("linha= document.getElementById('l1').value.toString();"); 
            out.println("if((linha!=null)&&(linha.length<1)&&(cont>0))"); 
            out.println("{"); 
            out.println("document.location.href='Batepapo?linha=*';"); 
            out.println("}"); 
            out.println("setTimeout('rele()',15000); cont++;"); // chama a funcão em 15 
            out.println("}");
            out.println("function chama(){ document.forms[0].l1.focus();rele();}");
            out.println("</script>");
            out.println("</head>");
            out.println("<body onload='chama();'>");
            out.println(" <form method='post' action='Batepapo'>");
            out.println("<p align='center'><font size='7' color='blue'> Bate Papo </font>");
            out.println("<br>");
            out.println("<textarea name='txtTexto' cols='100' rows='25' readonly>");
            out.println(texto);
            out.println("</textarea> </p>");
            out.println("<p align='center'>Mensagem:<input type='text' id ='l1' name='txtLinha' size='100'>");
            out.println("<input type='submit' value='Enviar' name='B1'></p>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");
        } 
        catch(Exception ex){
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Batepapo</title>"); 
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro:"+ex.getMessage()+"</h1>");
            out.println("</body>");
            out.println("</html>");
        }
        finally {            
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP
     * <code>GET</code> method.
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
     * Handles the HTTP
     * <code>POST</code> method.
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
