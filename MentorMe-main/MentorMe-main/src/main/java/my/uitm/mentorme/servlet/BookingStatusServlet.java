package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import jakarta.servlet.*;import java.io.IOException;
import my.uitm.mentorme.model.User;import my.uitm.mentorme.dao.BookingDAO;
@WebServlet("/booking-status") public class BookingStatusServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  User u=(User)req.getSession().getAttribute("currentUser");if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  if(!"TUTOR".equals(u.getRole())&&!"ADMIN".equals(u.getRole())){res.sendError(403);return;}
  try{new BookingDAO().updateStatus(Long.parseLong(req.getParameter("bookingId")),req.getParameter("status"));res.sendRedirect(req.getContextPath()+"/dashboard");}catch(Exception e){throw new ServletException(e);}
 }
}
