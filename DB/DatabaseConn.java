package DB;
import java.sql.*;
public class DatabaseConn {
    
        public static Connection getConnection(){
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/ecstp", "root", "7606852310");
                System.out.println("Driver found");
                return conn;
            } catch (Exception e) {
               
                System.out.println(e);
                return null;
            }
        
    }
}
