package my.uitm.mentorme.model;
import java.io.Serializable;
public class User implements Serializable {
 private long userId, facultyId; private String fullName, email, password, role;
 public User() {}
 public long getUserId(){return userId;} public void setUserId(long v){userId=v;}
 public long getFacultyId(){return facultyId;} public void setFacultyId(long v){facultyId=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
}
