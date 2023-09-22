package dao.impl;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import connection.DBConnection;
import dao.TransactionDao;
import dto.TransactionDTO;
import lombok.RequiredArgsConstructor;
import model.Entity;
import model.Supply;
import model.Transaction;
import model.TransactionType;
import query.TransactionQuery;
import utils.TransactionConverter;

@RequiredArgsConstructor
public class TransactionDaoImpl implements TransactionDao{

	private final DBConnection connection;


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

				transactions.add(TransactionConverter.toDto(transaction, supply, entity, transactionType));
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return null;
	}

	@Override
	public Transaction findById(int id) {
		connection.connect();
		Transaction transaction=new Transaction();
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(TransactionQuery.FIND_TRANSACTION)){
			preparedStatement.setInt(1, id);
			ResultSet result=preparedStatement.executeQuery();

			if(result.next()) {
				transaction.setSupply(result.getInt("supply"));
				transaction.setTransactionDate(result.getDate("transaction_date").toLocalDate());
				transaction.setEntity(result.getInt("entity"));
				transaction.setQuantity(result.getInt("quantity"));
				transaction.setTransactionType(result.getInt("transaction_type"));

			}else {
				JOptionPane.showMessageDialog(null, "Supply with this id(" + id +") not found", "Not Found",JOptionPane.ERROR_MESSAGE);
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return transaction;
	}

	@Override
	public void save(Transaction transaction) {
		connection.connect();

		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(TransactionQuery.CREATE_TRANSACTION,PreparedStatement.RETURN_GENERATED_KEYS)){
			preparedStatement.setInt(1, transaction.getSupply());
			preparedStatement.setDate(2, Date.valueOf(transaction.getTransactionDate()));
			preparedStatement.setInt(3, transaction.getEntity());
			preparedStatement.setInt(4, transaction.getQuantity());
			preparedStatement.setInt(5, transaction.getTransactionType());

			int affectedRows=preparedStatement.executeUpdate();

			if(affectedRows>0) {
				ResultSet generatedKeys=preparedStatement.getGeneratedKeys();

				if(generatedKeys.next()) {
					int transId=generatedKeys.getInt(1);
					JOptionPane.showMessageDialog(null,"Transaction ID: " + transId + " has been created.","Success",JOptionPane.INFORMATION_MESSAGE);
				}


			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding creating new transaction.","Error",JOptionPane.ERROR_MESSAGE);
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}

	}



}
