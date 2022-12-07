package model.connection;

import java.sql.*;
import javax.swing.JOptionPane;
public class DBConnection {
	
	private  final String USER="root";
	private  final String PASS="";
	//private  final String dbConn="jdbc:mysql://localhost:3307/dbcoa";
	private final String DBNAME="dbcoa";
	private final String DBHOST="localhost";
	private final String DBPORT="3307";
	private Connection sqlConn=null;
	
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			sqlConn=DriverManager.getConnection("jdbc:mysql://" + DBHOST +":" + DBPORT + "/" + DBNAME ,USER,PASS);
			
		}catch(ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(null,e,"Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public Connection getSQLConn() {
		return sqlConn;
	}

	public String getUSER() {
		return USER;
	}

	public String getPASS() {
		return PASS;
	}

	public String getDBNAME() {
		return DBNAME;
	}

	public String getDBHOST() {
		return DBHOST;
	}

	public String getDBPORT() {
		return DBPORT;
	}
	
	
}
