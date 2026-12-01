package my.uitm.mentorme.util;
import java.sql.*;
public class DBConnection {
 private static final String URL=System.getenv().getOrDefault("MENTORME_DB_URL","jdbc:mysql://localhost:3306/mentorme_db?useSSL=false&serverTimezone=UTC");
 private static final String USER=System.getenv().getOrDefault("MENTORME_DB_USER","root");
 private static final String PASSWORD=System.getenv().getOrDefault("MENTORME_DB_PASSWORD","");
 private DBConnection(){}
 public static Connection getConnection() throws SQLException {
  try { Class.forName("com.mysql.cj.jdbc.Driver"); }
  catch(ClassNotFoundException e){ throw new SQLException("MySQL JDBC Driver not found",e); }
  return DriverManager.getConnection(URL,USER,PASSWORD);
 }
}
