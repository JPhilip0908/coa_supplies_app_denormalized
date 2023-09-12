package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import connection.DBConnection;
import model.Supply;
import model.Transaction;
import model.Unit;
import query.SupplyQuery;
import query.TransactionQuery;
import view.dialogs.ChosenSuppliesDialog;
import view.dialogs.TransactionDialog;

public class TransactionController {

	
	private DBConnection connection;
	private Connection sqlConnection;
	private Supply supply;
	private Unit unit;
	private Transaction transaction;
	private PreparedStatement preparedStatement;
	private ResultSet result;
	public TransactionController(DBConnection connection) {
		this.connection=connection;
	}
	
	
	public void createTransaction(ChosenSuppliesDialog chosenSuppliesDialog) {
		try {
			preparedStatement=connection.getSQLConnection().prepareStatement(TransactionQuery.CREATE_TRANSACTION);
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(chosenSuppliesDialog,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	
	
	
	
	
}
