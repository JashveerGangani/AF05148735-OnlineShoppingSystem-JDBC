package OnlineShoppingSystem;

import java.sql.DriverManager;

import com.sun.jdi.connect.spi.Connection;

public class DBConnection {
	public static java.sql.Connection getConnection() {
		java.sql.Connection con= null;
		try {
			String url = "jdbc:mysql://localhost:3306/shopping";
			String user = "root";
			String password = "Jashveer@2004";
			
			con = DriverManager.getConnection(url, user,password);
		} catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}
}
