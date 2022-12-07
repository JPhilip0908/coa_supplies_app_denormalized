package controller;

import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import model.Item;
import model.Supply;
import model.Transaction;
import model.connection.DBConnection;
import model.interfaces.SQLStatements;
import view.InventoryForm;
import view.dialogs.ChosenSuppliesDialog;
import view.dialogs.TransactionDialog;


public class SuppliesControl implements SQLStatements{
	private Transaction transaction;
	private Supply supply;
	private DBConnection connect;
	private PreparedStatement pst;
	private ResultSet rs;
	private Connection sqlConn;
	private ChosenSuppliesDialog dlgSupplies;
	private List<Supply> supplies;
	private int added, consume;
	private InventoryForm frmInventory;
	private String action;
	private int diff;
	public SuppliesControl(List<Supply> supplies, ChosenSuppliesDialog dlgSupplies,InventoryForm frmInventory, String action) {
		connect=new DBConnection();
		connect.connectDB();
		sqlConn=connect.getSQLConn();
		
		this.transaction=new Transaction();
		this.dlgSupplies=dlgSupplies;
		this.frmInventory=frmInventory;
		this.action=action;
		supply=new Supply();
		System.out.println(action);
		displayTable(supplies);
		loadID();
		dlgSupplies.getHeader().getbtnExit().addActionListener((ActionEvent e)->{
			dlgSupplies.dispose();
			
			
		});
		
		dlgSupplies.addWindowFocusListener((new WindowAdapter() {
			
			public void windowGainedFocus(WindowEvent e) {
             dlgSupplies.getTablePanel().getTable().requestFocusInWindow();
             dlgSupplies.getTablePanel().getTable().editCellAt(0,3);
             dlgSupplies.getTablePanel().getTable().getEditorComponent().requestFocus();
                
            }
		}));
		
		dlgSupplies.getBtnAdd().addActionListener((ActionEvent e)->{
			saveSupplies();
			
		});
		
		dlgSupplies.getTableModel().addTableModelListener(new TableModelListener() {

			@Override
			public void tableChanged(TableModelEvent e) {
				
				int col=e.getColumn();
				int row=e.getFirstRow();
				if(col==3) {
					TableModel model=(TableModel) e.getSource();
					//String columnName=model.getColumnName(col)
					String str=  model.getValueAt(row, col).toString();
					if(str.isEmpty()) {
						dlgSupplies.getBtnAdd().setEnabled(false);
						
					}else {
						dlgSupplies.getBtnAdd().setEnabled(true);
					}
					
				}
				
			}
					
		});		
		
		dlgSupplies.getTxtDate().addActionListener((ActionEvent e)->{
			
			dlgSupplies.getDateChooser().showPopup();
			
		});

			
	}
	
	
	//display data to table
	private void displayTable(List<Supply> supplies) {
			dlgSupplies.getTableModel().setRowCount(0);
			
			for(Supply supply:supplies) {
				dlgSupplies.getTableModel().addRow(new Object[] {supply.getItemNo(),supply.getItemName(),supply.getUnit()});
			}
		
		
			
	}


	
	public void loadID() {
		try {
			pst=sqlConn.prepareStatement(MAX_TRANSNO);
			rs=pst.executeQuery();	
			while(rs.next()) transaction.setTransID(rs.getInt("trans_id"));
			dlgSupplies.getTxtTransID().setText(String.valueOf(transaction.getTransID()+1));
			
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
		}
	}

	
	
	private void saveSupplies() {
		try {
			int j=0;
			pst=sqlConn.prepareStatement(SEARCH_SUPPLIES);
			pst.setInt(1, Integer.parseInt(dlgSupplies.getTxtTransID().getText()));
			rs=pst.executeQuery();
			
			if(rs.next()) JOptionPane.showMessageDialog(null,"Transaction already exist","Already Exist!", JOptionPane.WARNING_MESSAGE);
			
			else {
				for(int i=0;i<dlgSupplies.getTablePanel().getTable().getRowCount();i++) {
					getData(i);	
					calculateQuantity(i);
					if(Integer.valueOf(dlgSupplies.getTableModel().getValueAt(i, 3).toString())==0) {
						JOptionPane.showMessageDialog(null,"The " +transaction.getItemName() + " value is zero", "", JOptionPane.WARNING_MESSAGE);
					}else {
						
						pst=sqlConn.prepareStatement(SAVE_SUPPLIES);
						pst.setInt(1, transaction.getTransID());
						pst.setInt(2, transaction.getItemNo());
						pst.setString(3, transaction.getItemName());
						pst.setString(4, transaction.getUnit());
						pst.setString(5, transaction.getAction());
						pst.setInt(6,transaction.getQuantity());
						pst.setInt(7, transaction.getDay());
						pst.setInt(8, transaction.getMonth());
						pst.setInt(9, transaction.getYear());
						pst.setString(10, transaction.getEntity());
					
						j=pst.executeUpdate();
						
					
						}
					}
					if(j==1) {
					JOptionPane.showMessageDialog(null,"Supply has been saved!","Saved", JOptionPane.INFORMATION_MESSAGE);
					loadTransactionDialog();
					
					dlgSupplies.dispose();
				}
			}
		}catch(SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
		}
		
	}
	private void calculateQuantity(int row) {
		
		try {
			int quantity=0;
			
			pst=sqlConn.prepareStatement(SEARCH_ITEM);
			pst.setInt(1,Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 0))));
			rs=pst.executeQuery();
			
			if(rs.next()) {
			
				supply.setQuantityAdded(rs.getInt("qty_added"));
				supply.setQuantityConsumed(rs.getInt("qty_consumed"));
				supply.setRemainingQuantity(rs.getInt("qty_remaining"));
			}		
			
			
			pst=sqlConn.prepareStatement(UPDATE_ITEMQUANTITY);
			
			if(action.equals("Add")) {
				
				added=Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 3)));
				quantity=supply.getQuantityAdded()+added;
				pst.setInt(1,quantity);
				pst.setInt(2, supply.getQuantityAdded());
				pst.setInt(3, supply.getRemainingQuantity()+added);
				pst.setInt(4, Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 0))));
				pst.executeUpdate();
			}
			else if(action.equals("Consume")) {
				consume=Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 3)));
				diff=supply.getRemainingQuantity()-consume;
				System.out.println(diff);
				if(diff<0) {
				//	diff=supply.getRemainingQuantity();
					JOptionPane.showMessageDialog(null,"Supply are not enough. Only " + supply.getRemainingQuantity()+ " " +transaction.getUnit()+"/s" + " of " + transaction.getItemName() +
							" will be given to the requestor.","",JOptionPane.INFORMATION_MESSAGE);
					transaction.setQuantity(consume);
					pst.setInt(3,0);	
					
				}else {
					pst.setInt(3, diff);
					transaction.setQuantity(consume);
				}
				quantity=supply.getQuantityConsumed()+consume;
				
				pst.setInt(1,supply.getQuantityAdded());
				pst.setInt(2, quantity);
				
				
				pst.setInt(4, Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 0))));
				pst.executeUpdate();
			}
			
			
			
			
		}catch(SQLException e) {
			e.printStackTrace();
			//JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
		}
	}
	private void getData(int row) {
		
		transaction.setTransID(Integer.parseInt(dlgSupplies.getTxtTransID().getText()));
		transaction.setItemNo(Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 0))));
		transaction.setItemName(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 1)));
		transaction.setUnit(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 2)));
		transaction.setAction(action);
		try {
			if(action.equals("Add"))transaction.setQuantity(Integer.parseInt(String.valueOf(dlgSupplies.getTableModel().getValueAt(row, 3))));
			
		}catch(NumberFormatException e) {
			transaction.setQuantity(0);
		}
		
		
		transaction.setDay(dlgSupplies.getDateChooser().getSelectedDate().getDay());
		transaction.setMonth((dlgSupplies.getDateChooser().getSelectedDate().getMonth()));
		transaction.setYear(dlgSupplies.getDateChooser().getSelectedDate().getYear());
		transaction.setEntity(dlgSupplies.getTxtEntity().getText());
	}
	
	
	private void loadTransactionDialog(){
		supply=new Supply();
		if (action.equals("Add")){
			
			TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
			TransactionControl transControl=new TransactionControl(supply,dlgTransaction,action);
			System.out.println(action);
			dlgTransaction.setVisible(true);
			
		}
		else if(action.equals("Consume")){
			 
			TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
			TransactionControl transControl=new TransactionControl(supply,dlgTransaction,action);
			System.out.println(action);
			
			dlgTransaction.setVisible(true);
		}
	}

}