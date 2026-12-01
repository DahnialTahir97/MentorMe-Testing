package my.uitm.mentorme.dao;
import my.uitm.mentorme.model.Tutor; import my.uitm.mentorme.util.DBConnection;
import java.sql.*; import java.util.*;
public class TutorDAO {
 public List<Tutor> findAll() throws SQLException {
  List<Tutor> list=new ArrayList<>();
  String sql="SELECT u.user_id,u.full_name,u.email,tp.tutor_profile_id,tp.bio,tp.hourly_rate FROM users u JOIN tutor_profile tp ON u.user_id=tp.user_id WHERE u.role='TUTOR' ORDER BY u.full_name";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()){
   while(r.next()){ Tutor t=new Tutor(); t.setUserId(r.getLong("user_id")); t.setFullName(r.getString("full_name")); t.setEmail(r.getString("email")); t.setTutorProfileId(r.getLong("tutor_profile_id")); t.setBio(r.getString("bio")); t.setHourlyRate(r.getBigDecimal("hourly_rate")); list.add(t); }
  } return list;
 }
 public long findProfileIdByUserId(long userId) throws SQLException {
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT tutor_profile_id FROM tutor_profile WHERE user_id=?")){
   p.setLong(1,userId); try(ResultSet r=p.executeQuery()){return r.next()?r.getLong(1):0;}
  }
 }
}
