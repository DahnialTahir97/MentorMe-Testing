package my.uitm.mentorme.model;
import java.time.LocalDate;
public class Booking {
 private long bookingId, studentId, tutorProfileId; private Long availabilityId;
 private LocalDate sessionDate; private String status;
 public long getBookingId(){return bookingId;} public void setBookingId(long v){bookingId=v;}
 public long getStudentId(){return studentId;} public void setStudentId(long v){studentId=v;}
 public long getTutorProfileId(){return tutorProfileId;} public void setTutorProfileId(long v){tutorProfileId=v;}
 public Long getAvailabilityId(){return availabilityId;} public void setAvailabilityId(Long v){availabilityId=v;}
 public LocalDate getSessionDate(){return sessionDate;} public void setSessionDate(LocalDate v){sessionDate=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
