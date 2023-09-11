package main;

import connection.DBConnection;
import controller.HostController;
import view.HostDialog;


public class Main {

	public static void main(String[] args) {
		
		 DBConnection connection=DBConnection.getInstance();
		 connection.connect();
		
	}
}

