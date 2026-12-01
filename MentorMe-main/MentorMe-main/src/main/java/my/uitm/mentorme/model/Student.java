package my.uitm.mentorme.model;
/** Student is a users record whose role is STUDENT; booking.student_id references users.user_id. */
public class Student extends User {
 public Student(){ setRole("STUDENT"); }
}
