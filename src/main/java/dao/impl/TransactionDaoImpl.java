package dao.impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import connection.DBConnection;
import dao.TransactionDao;
import dto.TransactionDTO;
import model.Entity;
import model.Supply;
import model.Transaction;
import model.TransactionType;
import query.TransactionQuery;

public class TransactionDaoImpl implements TransactionDao{
	
	private DBConnection connection;
	
	public TransactionDaoImpl(DBConnection connection) {
		this.connection=connection;
	}


	@Override
	public List<TransactionDTO> findAll() {
		connection.connect();
		List<TransactionDTO> transactions=new ArrayList<>();
		Entity entity=new Entity();
		Supply supply =new Supply();
		Transaction transaction=new Transaction();
		TransactionType transactionType=new TransactionType();
		try(PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(TransactionQuery.FIND_TRANSACTIONS)){
			ResultSet result=preparedStatement.executeQuery();
			
			while(result.next()) {
				transaction.setTransactionId(result.getInt("transaction_id"));
				supply.setName(result.getString("name"));
				transaction.setTransactionDate(result.getDate("transaction_date").toLocalDate());
				entity.setEntity(result.getString("entity"));
				transaction.setQuantity(result.getInt("quantity"));
				transactionType.setType(result.getString("type"));
				
				
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return null;
	}

	@Override
	public Transaction findById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(Transaction transaction) {
		// TODO Auto-generated method stub
		
	}

}
