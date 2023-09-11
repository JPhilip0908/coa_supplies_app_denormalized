package main;

import connection.DBConnection;


public class Main {

	public static void main(String[] args) {
		
		 DBConnection connection=DBConnection.getInstance();
		 connection.connect();
		
	}
}

