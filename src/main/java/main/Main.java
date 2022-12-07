package main;

import controller.InventoryControl;
import model.Supply;
import view.InventoryForm;


public class Main {

	public static void main(String[] args) {
		
	
	
		 Supply supply=new Supply();
		 InventoryForm frmInventory=new InventoryForm();
		 InventoryControl inventoryController=new InventoryControl(supply,frmInventory);
		 frmInventory.setVisible(true);
		 
	
	}
}

