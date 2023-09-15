package dao;

import java.util.List;

import dto.TransactionDTO;
import model.Transaction;



public interface TransactionDao {
	
	List<TransactionDTO> findAll();

	Transaction findById(int id);

	void save(Transaction transaction);

}
