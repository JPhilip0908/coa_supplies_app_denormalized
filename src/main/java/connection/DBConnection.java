package connection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;
public class DBConnection {
	
	private final String CONNECTION_URL="jdbc:mysql://localhost:3306/coa_supplies";
	private  Connection sqlConnection;
	
	
	private static DBConnection connection =null;
	
	
	public void connect() {
		
		try {
			sqlConnection=DriverManager.getConnection(CONNECTION_URL,"coa_team1","coa_team1");
			System.out.println("Connection successful");
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public Connection getSQLConnection() {
		return sqlConnection;
	}
	
	public static DBConnection getInstance() {
		if(connection==null) {
			connection=new DBConnection();
		}
		return connection;
	}
}
