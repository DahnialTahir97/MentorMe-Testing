package my.uitm.mentorme.dao;
import my.uitm.mentorme.model.User;
import my.uitm.mentorme.util.DBConnection;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
public class UserDAO {
 public User findByEmail(String email) throws SQLException {
  String sql="SELECT user_id,full_name,email,password,role,COALESCE(faculty_id,0) faculty_id FROM users WHERE email=?";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,email); try(ResultSet r=p.executeQuery()){ if(!r.next()) return null;
    User u=new User(); u.setUserId(r.getLong("user_id")); u.setFullName(r.getString("full_name"));
    u.setEmail(r.getString("email")); u.setPassword(r.getString("password"));
    u.setRole(r.getString("role")); u.setFacultyId(r.getLong("faculty_id")); return u;
   }
  }
 }
 public boolean passwordMatches(String raw, String stored) {
  if(raw==null || stored==null) return false;
  try { return BCrypt.checkpw(raw,stored); } catch(IllegalArgumentException ex) { return raw.equals(stored); }
 }
 public boolean register(User u) throws SQLException {
  String sql="INSERT INTO users(full_name,email,password,role,faculty_id) VALUES(?,?,?,?,?)";
  try(Connection c=DBConnection.getConnection()){
   c.setAutoCommit(false);
   try(PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
    p.setString(1,u.getFullName()); p.setString(2,u.getEmail());
    p.setString(3,BCrypt.hashpw(u.getPassword(),BCrypt.gensalt()));
    p.setString(4,u.getRole()); if(u.getFacultyId()>0)p.setLong(5,u.getFacultyId());else p.setNull(5,Types.BIGINT);
    if(p.executeUpdate()!=1) { c.rollback(); return false; }
    try(ResultSet keys=p.getGeneratedKeys()){
     if(keys.next() && "TUTOR".equals(u.getRole())){
      try(PreparedStatement tp=c.prepareStatement("INSERT INTO tutor_profile(user_id,bio,hourly_rate) VALUES(?,?,?)")){
       tp.setLong(1,keys.getLong(1)); tp.setString(2,"New MentorMe tutor"); tp.setBigDecimal(3,new java.math.BigDecimal("0.00")); tp.executeUpdate();
      }
     }
    }
    c.commit(); return true;
   } catch(SQLException ex){c.rollback();throw ex;}
  }
 }
}
