package my.uitm.mentorme.dao;
import my.uitm.mentorme.model.Subject;
import my.uitm.mentorme.util.DBConnection;
import java.sql.*; import java.util.*;
public class SubjectDAO {
 public List<Subject> findAll() throws SQLException {
  List<Subject> out=new ArrayList<>();
  String sql="SELECT subject_id,subject_code,subject_name,faculty_id FROM subject ORDER BY subject_code";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){
   while(r.next()){Subject s=new Subject();s.setSubjectId(r.getLong("subject_id"));s.setSubjectCode(r.getString("subject_code"));s.setSubjectName(r.getString("subject_name"));s.setFacultyId(r.getLong("faculty_id"));out.add(s);}
  } return out;
 }
 public void save(Subject s) throws SQLException {
  String sql=s.getSubjectId()>0?"UPDATE subject SET subject_code=?,subject_name=?,faculty_id=? WHERE subject_id=?":"INSERT INTO subject(subject_code,subject_name,faculty_id) VALUES(?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,s.getSubjectCode());p.setString(2,s.getSubjectName());p.setLong(3,s.getFacultyId());
   if(s.getSubjectId()>0)p.setLong(4,s.getSubjectId());p.executeUpdate();
  }
 }
 public void delete(long id) throws SQLException {
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM subject WHERE subject_id=?")){
   p.setLong(1,id);p.executeUpdate();
  }
 }
}
