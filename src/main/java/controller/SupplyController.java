package controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import connection.DBConnection;
import model.Supply;
import model.Transaction;
import model.TransactionType;
import query.SupplyQuery;
import view.MainView;
import view.dialogs.TransactionDialog;

public class SupplyController {


	private DBConnection connection;
	private PreparedStatement preparedStatement;
	private ResultSet result;
	private MainView mainView;
	private Supply supply;
	private Transaction transaction;
	private TransactionType transactionType;


	public SupplyController(DBConnection connection) {
		this.connection=connection;
	}

	public void viewSupply(MainView mainView) {
		try {
			preparedStatement=connection.getSQLConnection().prepareStatement(SupplyQuery.VIEW_SUPPLIES_AND_CONSUMED);
			result=preparedStatement.executeQuery();


			mainView.getTableModel().setRowCount(0);
			while(result.next()) {
				mainView.getTableModel().addColumn(new Object[]{
						result.getInt("supply_id"),
						result.getString("name"),
						result.getString("description"),
						result.getString("unit"),
						result.getInt("quantity"),
						result.getInt("consumed")

				});


			}
		}catch(SQLException | NullPointerException ex) {
			JOptionPane.showMessageDialog(mainView,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public void viewSupply(TransactionDialog transactionDialog) {
		try {
			preparedStatement = connection.getSQLConnection().prepareStatement(SupplyQuery.VIEW_SUPPLIES);
			
			transactionDialog.getTableModel().setRowCount(0);
			
			while(result.next()) {
				transactionDialog.getTableModel().addColumn(new Object[]{false,
						result.getInt("supply_id"),
						result.getString("name"),
						result.getString("description"),
						result.getString("unit"),
						result.getInt("quantity"),

				});
			}
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(transactionDialog,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}
}

