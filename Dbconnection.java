package connectivity;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbconnection {
	public static Connection getconnection() {
	String url="jdbc:mysql://localhost:3306/smartcity";
	String user ="root";
	String password ="sapana42";
	Connection con =null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
			 con = DriverManager.getConnection(url,user,password);
	
	} catch (Exception e) {
		
		e.printStackTrace();
	} 
	return con;
	}


		
	}
