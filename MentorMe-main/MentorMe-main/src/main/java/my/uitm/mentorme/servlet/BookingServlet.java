package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import jakarta.servlet.*;import java.io.IOException;import java.time.LocalDate;
import my.uitm.mentorme.model.*;import my.uitm.mentorme.dao.*;
@WebServlet("/booking") public class BookingServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  User u=(User)req.getSession().getAttribute("currentUser");if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  try{req.setAttribute("tutors",new TutorDAO().findAll());req.getRequestDispatcher("/booking.jsp").forward(req,res);}catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  User u=(User)req.getSession().getAttribute("currentUser");if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  if(!"STUDENT".equals(u.getRole())){res.sendError(403);return;}
  try{
   Booking b=new Booking();b.setStudentId(u.getUserId());b.setTutorProfileId(Long.parseLong(req.getParameter("tutorProfileId")));
   String aid=req.getParameter("availabilityId");if(aid!=null&&!aid.isBlank())b.setAvailabilityId(Long.parseLong(aid));
   b.setSessionDate(LocalDate.parse(req.getParameter("sessionDate")));
   if(b.getSessionDate().isBefore(LocalDate.now()))throw new IllegalArgumentException("Past date");
   new BookingDAO().create(b);res.sendRedirect(req.getContextPath()+"/dashboard?booking=success");
  }catch(Exception e){req.setAttribute("error","Booking unsuccessful. Check the tutor, availability ID and session date.");doGet(req,res);}
 }
}
