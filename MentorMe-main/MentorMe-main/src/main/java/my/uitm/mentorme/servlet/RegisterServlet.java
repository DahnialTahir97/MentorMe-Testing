package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import jakarta.servlet.*;
import my.uitm.mentorme.dao.UserDAO; import my.uitm.mentorme.model.User;
import java.io.IOException; import java.util.Arrays;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{req.getRequestDispatcher("/register.jsp").forward(req,res);}
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  String name=req.getParameter("fullName"),email=req.getParameter("email"),password=req.getParameter("password"),role=req.getParameter("role");
  String faculty=req.getParameter("facultyId");
  if(name==null||email==null||password==null||password.length()<6||!Arrays.asList("STUDENT","TUTOR","PARENT").contains(role)){
   req.setAttribute("error","Sila lengkapkan maklumat. Password minimum 6 aksara.");req.getRequestDispatcher("/register.jsp").forward(req,res);return;
  }
  try{User u=new User();u.setFullName(name.trim());u.setEmail(email.trim().toLowerCase());u.setPassword(password);u.setRole(role);
   if(faculty!=null&&!faculty.isBlank())u.setFacultyId(Long.parseLong(faculty));
   if(new UserDAO().register(u)){res.sendRedirect(req.getContextPath()+"/login?registered=1");}
   else{req.setAttribute("error","Pendaftaran tidak berjaya.");req.getRequestDispatcher("/register.jsp").forward(req,res);}
  }catch(Exception e){req.setAttribute("error","Email mungkin telah digunakan.");req.getRequestDispatcher("/register.jsp").forward(req,res);}
 }
}
