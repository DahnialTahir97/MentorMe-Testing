package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import jakarta.servlet.*;
import my.uitm.mentorme.dao.UserDAO; import my.uitm.mentorme.model.User;
import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{req.getRequestDispatcher("/login.jsp").forward(req,res);}
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  String email=req.getParameter("email"), password=req.getParameter("password");
  try{User u=new UserDAO().findByEmail(email);
   if(u!=null && new UserDAO().passwordMatches(password,u.getPassword())){HttpSession s=req.getSession();s.setAttribute("currentUser",u);res.sendRedirect(req.getContextPath()+"/dashboard");}
   else{req.setAttribute("error","Email atau password tidak tepat.");req.getRequestDispatcher("/login.jsp").forward(req,res);}
  }catch(Exception e){throw new ServletException(e);}
 }
}
