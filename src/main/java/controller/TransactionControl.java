package controller;

import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import model.Host;
import model.Item;
import model.Supply;
import model.connection.DBConnection;
import model.interfaces.SQLStatements;
import view.dialogs.ChosenSuppliesDialog;
import view.dialogs.TransactionDialog;



public class TransactionControl implements SQLStatements {
	
	
	private Item item;
	private Supply supply;
	private DBConnection connect;
	private Connection sqlConn;
	private PreparedStatement pst;
	private ResultSet rs;
	private TransactionDialog dlgTransaction;
	private ChosenSuppliesDialog dlgSupplies;
	private String action;
	private List<Supply> supplies;
	private Host host;
	
	public TransactionControl(Host host,Supply supply,TransactionDialog dlgTransaction,String action) {
		this.host=host;
		connect=new DBConnection();
		connect.setDBHost(this.host.getHost());
		connect.connectDB();
		sqlConn=connect.getSQLConn();
		
		this.supply=supply;
		this.dlgTransaction=dlgTransaction;
		this.action=action;
		
		displayTable();
		
		this.dlgTransaction.getHeader().getbtnExit().addActionListener((ActionEvent e)->{this.dlgTransaction.dispose();});
		
		this.dlgTransaction.getBtnChoose().addActionListener((ActionEvent e)->{ showSuppliesDialog();});
		
		this.dlgTransaction.getTableModel().addTableModelListener(new TransactionTableListener());
		
		this.dlgTransaction.getTxtSearch().getDocument().addDocumentListener(new SearchListener());
		
	}
	private void showSuppliesDialog() {
		supplies=getTableData();
		dlgSupplies=new ChosenSuppliesDialog(dlgTransaction);
		SuppliesControl suppliesControl=new SuppliesControl(host,supplies,dlgSupplies,dlgTransaction.getFrmInventory(),action);
		System.out.println(action);
		if(action.equals("Add")) dlgSupplies.getBtnAdd().setText("Approve");
		else dlgSupplies.getBtnAdd().setText("Request");
		dlgSupplies.setVisible(true);
		dlgTransaction.dispose();
		
	}

	//display data to table
		private void displayTable() {
			
			try {
				pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
				rs=pst.executeQuery();
				
				dlgTransaction.getTableModel().setRowCount(0);
				
				while(rs.next()) {
					
						if(action.equals("Consume")) {
							if(rs.getInt("qty_remaining")==0) continue;
							else {
								dlgTransaction.getTableModel().addRow(new Object[] {false,
								rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_remaining")});
							}}
						else if(action.equals("Add")) {
							dlgTransaction.getTableModel().addRow(new Object[] {false,
							rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_remaining")});
						}
				
				}
			}catch(SQLException e) {
				JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
			}
			refreshTableData();
		}
	
		//get selected data from table
		private List<Supply> getTableData() {
			supplies=new ArrayList<>();
			
			
			
			for(int i=0;i<dlgTransaction.getTableModel().getRowCount();i++) {
				
				boolean checked=(boolean)dlgTransaction.getTable().getValueAt(i, 0);
				supply.setItemNo(Integer.valueOf(String.valueOf(dlgTransaction.getTable().getValueAt(i, 1))));
				supply.setItemName(String.valueOf(dlgTransaction.getTable().getValueAt(i, 2)));
				supply.setUnit(String.valueOf(dlgTransaction.getTableModel().getValueAt(i, 3)));
				supply.setRemainingQuantity(Integer.valueOf(String.valueOf(dlgTransaction.getTable().getValueAt(i, 4))));
				
				if(checked) {
					supplies.add(new Supply(supply.getItemNo(),supply.getItemName(),supply.getUnit(),supply.getRemainingQuantity()));
				}
				else {continue;}
				}
				return supplies;
			}
			
		
		public void refreshTableData() {
			
			try {
				pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
				rs=pst.executeQuery();
				dlgTransaction.getInventoryTableModel().setRowCount(0);
				while(rs.next()) {
					dlgTransaction.getInventoryTableModel().addRow(new Object[] {
							rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_added"),rs.getInt("qty_consumed"),rs.getInt("qty_remaining")});
					
					
				}
			}catch(SQLException e) {
				JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
			}
		}
		
		private void searchItem() {
		
			for(int i=0;i<dlgTransaction.getTable().getRowCount();i++) {
				
					
					Object value=dlgTransaction.getTable().getValueAt(i, 2);
					if(value!=null && (value.toString().matches("^(?i)" + Pattern.quote(dlgTransaction.getTxtSearch().getText())+".*") ||
							value.toString().matches(dlgTransaction.getTxtSearch().getText()))){
						dlgTransaction.getTable().scrollRectToVisible(dlgTransaction.getTable().getCellRect(i, 2, true));
						dlgTransaction.getTable().setRowSelectionInterval(i, i);	
					}
					
			}
		}
		
		private class TransactionTableListener implements TableModelListener{

			@Override
			public void tableChanged(TableModelEvent e) {
					int row=e.getFirstRow();
					int col=e.getColumn();
						
					if(col==0) {
						TableModel model=(TableModel) e.getSource();
						String columnName=model.getColumnName(col);
						Boolean checked=(Boolean) model.getValueAt(row, col);
						if(checked) {
							dlgTransaction.getBtnChoose().setEnabled(true);
						}else {
							dlgTransaction.getBtnChoose().setEnabled(false);
						}
					}
					
			
			}
		}
		
		private class SearchListener implements DocumentListener{
			
			@Override
			public void insertUpdate(DocumentEvent e) {
				searchItem();
				dlgTransaction.getTable().repaint();
				
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				searchItem();
				dlgTransaction.getTable().repaint();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
//				searchItem();
//				dlgTransaction.getTable().repaint();
				
			}
		}
}
