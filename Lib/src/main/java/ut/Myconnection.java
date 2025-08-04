package ut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Myconnection {
	public static Connection getConnect() throws SQLException, ClassNotFoundException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");

	String url = "jdbc:mysql://localhost:3306/LibMang";
    String user = "root";
    String password = "root";


        Connection con = DriverManager.getConnection(url, user, password);
        System.out.println("Connected successfully!");
		return con;

}
}
