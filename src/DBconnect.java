import java.sql.*;
public class DBconnect {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url="jdbc:mysql://localhost:3306/medical_app_base";
        String username="root";
        String password="root1234";
        return DriverManager.getConnection(url,username,password);
    }
}
