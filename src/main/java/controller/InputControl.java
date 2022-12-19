package controller;

import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

import model.Host;
import model.Supply;
import model.connection.DBConnection;
import model.interfaces.SQLStatements;
import view.dialogs.InventoryInputDialog;
import view.functions.DigitOnlyFormat;
import view.functions.JTextFieldLimit;


public class InputControl implements SQLStatements {
	private Supply supply;
	private InventoryInputDialog dlgInventoryInput;
	private DBConnection connect;
	private Connection sqlConn;
	private PreparedStatement pst;
	private ResultSet rs;
	private int quantity;
	private Host host;
	
	public InputControl(Host host,Supply supply, InventoryInputDialog dlgInventoryInput){
		
		this.host=host;
		connect=new DBConnection();
		connect.setDBHost(host.getHost());
		connect.connectDB();
		sqlConn=connect.getSQLConn();
		
		this.supply=supply;
		this.dlgInventoryInput=dlgInventoryInput;
		this.quantity=Integer.valueOf(dlgInventoryInput.getTxtRemaining().getText().isEmpty()?"0":dlgInventoryInput.getTxtRemaining().getText());
		
		
		
		
		this.dlgInventoryInput.getHeader().getbtnExit().addActionListener((ActionEvent e)->{dlgInventoryInput.dispose();});
		
		this.dlgInventoryInput.addWindowFocusListener(new InputFocusListener());
		
		
		this.dlgInventoryInput.getBtnSave().addActionListener((ActionEvent e)->{
			
		if( this.dlgInventoryInput.getAction().equals("New"))	saveItem();
		else if(this.dlgInventoryInput.getAction().equals("Update")) updateItem();
		
		});
		
		
		
		this.dlgInventoryInput.getTxtAdded().addKeyListener(new DigitOnlyFormat());
		this.dlgInventoryInput.getTxtAdded().setDocument(new JTextFieldLimit(3));
		
		
		
		this.dlgInventoryInput.getTxtConsumed().addKeyListener(new DigitOnlyFormat());
		this.dlgInventoryInput.getTxtConsumed().setDocument(new JTextFieldLimit(3));
		
		
		
	}
	//load ID to be issued to the new item
	public void loadID() {
		try {
			pst=sqlConn.prepareStatement(MAX_ITEMID);
			rs=pst.executeQuery();
			
			while(rs.next()) supply.setItemNo(rs.getInt("item_id"));
			
			dlgInventoryInput.getTxtID().setText(String.valueOf(supply.getItemNo()+1));
			
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	//save new item
	private void saveItem() {
		try {
			pst=sqlConn.prepareStatement(SEARCH_ITEM);
			pst.setInt(1, Integer.parseInt(dlgInventoryInput.getTxtID().getText()));
			rs=pst.executeQuery();
			
			if(rs.next()) {
				JOptionPane.showMessageDialog(null,"Item already exist!","Already Exist!", JOptionPane.WARNING_MESSAGE);
			}
			else {
				getData();
				
				pst=sqlConn.prepareStatement(SAVE_ITEM);
				pst.setInt(1, supply.getItemNo());
				pst.setString(2, supply.getItemName());
				pst.setString(3,supply.getUnit());
				pst.setInt(4,supply.getQuantityAdded());
				pst.setInt(5, supply.getQuantityConsumed());
				pst.setInt(6, supply.getRemainingQuantity());
				
				int i=pst.executeUpdate();
				
				if(i==1) {
					JOptionPane.showMessageDialog(null,"Item " + supply.getItemName() 
					+ " has been saved!","Saved", JOptionPane.INFORMATION_MESSAGE);
					refreshTableData();
					dlgInventoryInput.dispose();
				}
			}
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	//update item
	private void updateItem() {
		getData();
		try {
			pst=sqlConn.prepareStatement(UPDATE_ITEM);
			pst.setString(1, supply.getItemName());
			pst.setString(2, supply.getUnit());
			pst.setInt(3, supply.getQuantityAdded());
			pst.setInt(4, supply.getQuantityConsumed());
			pst.setInt(5, supply.getRemainingQuantity());
			pst.setInt(6, supply.getItemNo());
			
			int i=pst.executeUpdate();
			
			if(i==1) {
				JOptionPane.showMessageDialog(null, "Item " + supply.getItemName() + " has been updated!", "Updated", JOptionPane.INFORMATION_MESSAGE);
				refreshTableData();
				dlgInventoryInput.dispose();
				
			}
		}
		catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	//getting data from textfields
	private void getData() {
		supply.setItemNo(Integer.parseInt(dlgInventoryInput.getTxtID().getText()));
		supply.setItemName(dlgInventoryInput.getTxtItem().getText());
		supply.setUnit(dlgInventoryInput.getCbxUnit().getSelectedItem().toString());
		supply.setQuantityAdded(dlgInventoryInput.getTxtAdded().getText().isEmpty()?0:(Integer.parseInt(dlgInventoryInput.getTxtAdded().getText())));
		supply.setQuantityConsumed(dlgInventoryInput.getTxtConsumed().getText().isEmpty()?0:(Integer.parseInt(dlgInventoryInput.getTxtConsumed().getText())));
		supply.setRemainingQuantity(dlgInventoryInput.getTxtRemaining().getText().equals("To be filled when adding supplies")? 0:(Integer.parseInt(dlgInventoryInput.getTxtRemaining().getText())));
				}
	
	//after saving new item/updating the item, this will be called in the inventory main form
	private void refreshTableData() {
		
		try {
			pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
			rs=pst.executeQuery();
			dlgInventoryInput.getTableModel().setRowCount(0);
			while(rs.next()) {
				dlgInventoryInput.getTableModel().addRow(new Object[] {
						rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_added"),rs.getInt("qty_consumed"),rs.getInt("qty_remaining")});
				
				
			}
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private class InputFocusListener extends WindowAdapter{
		@Override
		public void windowGainedFocus(WindowEvent e) {
			
            dlgInventoryInput.getTxtItem().requestFocusInWindow();
        }
	}
	
	
}
