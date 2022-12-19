package model.connection;

import java.sql.*;
import javax.swing.JOptionPane;
public class DBConnection {
	
	private  final String USER="root";
	private  final String PASS="";
	//private  final String dbConn="jdbc:mysql://localhost:3307/dbcoa";
	private final String DBNAME="dbcoa";
	private  String dbHost;
	private final String DBPORT="3307";
	private Connection sqlConn;
	
	
	
	public void connectDB() {
		
		try {
			
			int rsdb=-1;
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			sqlConn=DriverManager.getConnection("jdbc:mysql://" + dbHost +":" + DBPORT + "/"  ,USER,PASS);
			try (Statement statement = sqlConn.createStatement()) {
				rsdb = statement.executeUpdate("CREATE DATABASE IF NOT EXISTS "+DBNAME);
			}
			if(rsdb == 1){
				System.out.println("Database created successfully");
				}
				else{
				System.out.println("Database selected: " + DBNAME);
				}
		}catch( SQLException | ClassNotFoundException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
			
		}	
		
		try {
				
			
			sqlConn=DriverManager.getConnection("jdbc:mysql://" + dbHost +":" + DBPORT + "/" + DBNAME ,USER,PASS);
				
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
			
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

	public String getDBHost() {
		return dbHost;
	}
	
	public void setDBHost(String dbHost) {
		this.dbHost=dbHost;
	}

	public String getDBPORT() {
		return DBPORT;
	}
	
	
}
