package controller;

import connection.DBConnection;
import view.dialogs.SupplyControlDialog;

public class SupplyControlDialogController {

	private SupplyControlDialog supplyControlDialog;
	private DBConnection connection;
	
	
	public SupplyControlDialogController(SupplyControlDialog supplyControlDialog, DBConnection connection) {
		this.supplyControlDialog=supplyControlDialog;
		this.connection=connection;
		connection.connect();
	}
	
	
}
