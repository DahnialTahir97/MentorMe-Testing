package my.uitm.mentorme.dao;
import my.uitm.mentorme.model.Booking;
import my.uitm.mentorme.util.DBConnection;
import java.sql.*; import java.util.*;
public class BookingDAO {
 public boolean create(Booking b) throws SQLException {
  String sql="INSERT INTO booking(student_id,tutor_profile_id,availability_id,session_date,status) VALUES(?,?,?,?, 'PENDING')";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
   p.setLong(1,b.getStudentId()); p.setLong(2,b.getTutorProfileId());
   if(b.getAvailabilityId()!=null && b.getAvailabilityId()>0)p.setLong(3,b.getAvailabilityId());else p.setNull(3,Types.BIGINT);
   p.setDate(4,java.sql.Date.valueOf(b.getSessionDate())); return p.executeUpdate()==1;
  }
 }
 public List<Map<String,String>> findForUser(long userId,String role) throws SQLException {
  List<Map<String,String>> list=new ArrayList<>();
  String sql="SELECT b.booking_id,b.session_date,b.status,s.full_name student_name,t.full_name tutor_name FROM booking b JOIN users s ON b.student_id=s.user_id JOIN tutor_profile tp ON b.tutor_profile_id=tp.tutor_profile_id JOIN users t ON tp.user_id=t.user_id WHERE (?='ADMIN' OR (?='STUDENT' AND b.student_id=?) OR (?='TUTOR' AND tp.user_id=?)) ORDER BY b.session_date DESC";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,role); p.setString(2,role); p.setLong(3,userId); p.setString(4,role); p.setLong(5,userId);
   try(ResultSet r=p.executeQuery()){while(r.next()){Map<String,String> m=new HashMap<>();m.put("bookingId",r.getString("booking_id"));m.put("date",r.getString("session_date"));m.put("status",r.getString("status"));m.put("student",r.getString("student_name"));m.put("tutor",r.getString("tutor_name"));list.add(m);}}
  } return list;
 }
 public boolean updateStatus(long bookingId,String status) throws SQLException {
  if(!Arrays.asList("APPROVED","REJECTED","COMPLETED","CANCELLED").contains(status)) return false;
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("UPDATE booking SET status=? WHERE booking_id=?")){
   p.setString(1,status);p.setLong(2,bookingId);return p.executeUpdate()==1;
  }
 }
}
