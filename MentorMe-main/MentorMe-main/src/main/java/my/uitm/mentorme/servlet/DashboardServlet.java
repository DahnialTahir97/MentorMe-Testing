package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import jakarta.servlet.*;import java.io.IOException;
import my.uitm.mentorme.model.User;import my.uitm.mentorme.dao.*;
@WebServlet("/dashboard") public class DashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  User u=(User)req.getSession().getAttribute("currentUser");if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  try{req.setAttribute("bookings",new BookingDAO().findForUser(u.getUserId(),u.getRole()));if("STUDENT".equals(u.getRole()))req.setAttribute("tutors",new TutorDAO().findAll());}
  catch(Exception e){throw new ServletException(e);}
  req.getRequestDispatcher("/dashboard.jsp").forward(req,res);
 }
}
