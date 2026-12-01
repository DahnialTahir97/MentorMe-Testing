package my.uitm.mentorme.model;
import java.math.BigDecimal;
public class Tutor extends User {
 private long tutorProfileId; private String bio; private BigDecimal hourlyRate=BigDecimal.ZERO;
 public Tutor(){setRole("TUTOR");}
 public long getTutorProfileId(){return tutorProfileId;} public void setTutorProfileId(long v){tutorProfileId=v;}
 public String getBio(){return bio;} public void setBio(String v){bio=v;}
 public BigDecimal getHourlyRate(){return hourlyRate;} public void setHourlyRate(BigDecimal v){hourlyRate=v;}
}
