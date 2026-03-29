package Dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoiDatabase {
	static String url="jdbc:mysql://localhost:3306/jvck";
	static String user="root";
	static String Password="";
	
	public static Connection LayKetNoi() {
		Connection KetNoi=null;
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 KetNoi=DriverManager.getConnection(url,user,Password);
		 }catch(Exception ex) {
			 ex.printStackTrace();
		 }
		return KetNoi;
		
	}
	
	public static void NgatKetNoi(Connection connection) {
		try {
			if(connection!=null) {
				connection.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
