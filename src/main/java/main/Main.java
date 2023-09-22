package main;

import connection.DBConnection;
import controller.MainViewController;
import view.MainView;



public class Main {

	public static void main(String[] args) {
		DBConnection connection=DBConnection.getInstance();
		MainView mainView=new MainView();
		MainViewController mainViewController =new MainViewController(mainView,connection);
		mainView.setVisible(true);
		 
	}
}

