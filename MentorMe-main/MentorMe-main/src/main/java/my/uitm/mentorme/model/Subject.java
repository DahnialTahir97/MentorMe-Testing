package my.uitm.mentorme.model;
public class Subject {
 private long subjectId, facultyId; private String subjectCode, subjectName;
 public long getSubjectId(){return subjectId;} public void setSubjectId(long v){subjectId=v;}
 public long getFacultyId(){return facultyId;} public void setFacultyId(long v){facultyId=v;}
 public String getSubjectCode(){return subjectCode;} public void setSubjectCode(String v){subjectCode=v;}
 public String getSubjectName(){return subjectName;} public void setSubjectName(String v){subjectName=v;}
}
