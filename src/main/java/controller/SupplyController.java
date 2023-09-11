package controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import connection.DBConnection;
import model.Supply;
import model.Transaction;
import model.TransactionType;
import model.interfaces.SupplyQuery;
import view.MainView;

public class SupplyController {


	private DBConnection connection;
	private PreparedStatement preparedStatement;
	private ResultSet result;
	private MainView mainView;
	private Supply supply;
	private Transaction transaction;
	private TransactionType transactionType;


	public SupplyController(DBConnection connection,MainView mainView) {
		this.connection=connection;
		this.mainView=mainView;



	}

	public void displaySupplies() {
		try {
			preparedStatement=connection.getSQLConnection().prepareStatement(SupplyQuery.VIEW_SUPPLIES);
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
}

