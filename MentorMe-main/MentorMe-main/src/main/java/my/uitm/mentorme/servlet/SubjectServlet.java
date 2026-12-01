package my.uitm.mentorme.servlet;
import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import jakarta.servlet.*;
import java.io.IOException; import my.uitm.mentorme.model.*; import my.uitm.mentorme.dao.*;
@WebServlet("/subjects")
public class SubjectServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
  User u=(User)req.getSession().getAttribute("currentUser");
  if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  try{req.setAttribute("subjects",new SubjectDAO().findAll());req.getRequestDispatcher("/subjects.jsp").forward(req,res);}
  catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
  User u=(User)req.getSession().getAttribute("currentUser");
  if(u==null){res.sendRedirect(req.getContextPath()+"/login");return;}
  if(!"ADMIN".equals(u.getRole())){res.sendError(403);return;}
  try{
   SubjectDAO dao=new SubjectDAO();String action=req.getParameter("action");
   if("delete".equals(action))dao.delete(Long.parseLong(req.getParameter("subjectId")));
   else {Subject s=new Subject();s.setSubjectId(req.getParameter("subjectId")==null||req.getParameter("subjectId").isBlank()?0:Long.parseLong(req.getParameter("subjectId")));s.setSubjectCode(req.getParameter("subjectCode").trim());s.setSubjectName(req.getParameter("subjectName").trim());s.setFacultyId(Long.parseLong(req.getParameter("facultyId")));dao.save(s);}
   res.sendRedirect(req.getContextPath()+"/subjects");
  }catch(Exception e){req.setAttribute("error","Unable to save changes. Check the subject details and faculty ID.");doGet(req,res);}
 }
}
