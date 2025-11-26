package util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class DBU {
	public static Connection connect() {
		Connection conn = null;
		Properties pro = new Properties();
		String path = "LibraryManagement.properties";
		
		InputStream is = DBU.class.getResourceAsStream(path);
		try {
			pro.load(is);
			String driver = pro.getProperty("driver");
			String url = pro.getProperty("url");
			String id = pro.getProperty("username");
			String pass = pro.getProperty("password");		
			Class.forName(driver);
			conn = DriverManager.getConnection(url, id, pass);
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return conn;
	}
	public static void disconnect(Connection conn, Statement st, ResultSet rs) {

		try {
			if(rs!=null) rs.close();
			if(st!=null) st.close();
			if(conn!=null) conn.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
