package utils;

import dto.TransactionDTO;
import model.Entity;
import model.Supply;
import model.Transaction;
import model.TransactionType;

public class TransactionConverter {

public static TransactionDTO toDto(Transaction transaction,Supply supply,Entity entity, TransactionType transactionType) {
	return new TransactionDTO(transaction.getTransactionId(),
			supply.getName(),
			transaction.getTransactionDate(),
			entity.getEntity(),
			transaction.getQuantity(),
			transactionType.getType());
}
}
