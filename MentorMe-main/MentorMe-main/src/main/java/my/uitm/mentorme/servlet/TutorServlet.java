package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import jakarta.servlet.*;import java.io.IOException;
import my.uitm.mentorme.dao.TutorDAO;
@WebServlet("/tutors") public class TutorServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{try{req.setAttribute("tutors",new TutorDAO().findAll());req.getRequestDispatcher("/tutors.jsp").forward(req,res);}catch(Exception e){throw new ServletException(e);}}
}
