package main;

import controller.HostController;
import view.HostDialog;


public class Main {

	public static void main(String[] args) {
		
		 
		HostDialog dlgHost=new HostDialog();
		HostController controller=new HostController(dlgHost);
		dlgHost.setVisible(true);
	}
}

