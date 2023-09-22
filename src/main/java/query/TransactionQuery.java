package query;

public interface TransactionQuery {

	
	String CREATE_TRANSACTION="INSERT INTO transaction(supply,"
			+ "transaction_date, "
			+ "entity, "
			+ "quantity, "
			+ "transaction_type)"
			+ "VALUES(?,?,?,?,?)";
	
	String FIND_TRANSACTIONS="SELECT "
			+ "transaction_id, "
			+ "supply.name, "
			+ "transaction_date, "
			+ "entity.entity, "
			+ "transaction.quantity, "
			+ "transaction_type.type "
			+ "FROM transaction "
			+ "LEFT JOIN supply ON transaction.supply=supply_id "
			+ "LEFT JOIN entity ON transaction.entity = entity.id "
			+ "LEFT JOIN transaction_type ON transaction.transaction_type=transaction_type.type_id";
	
	String FIND_TRANSACTION="SELECT "
			+ "transaction_id, "
			+ "supply.name, "
			+ "transaction_date, "
			+ "entity.entity, "
			+ "transaction.quantity, "
			+ "transaction_type.type "
			+ "FROM transaction "
			+ "LEFT JOIN supply ON transaction.supply=supply_id "
			+ "LEFT JOIN entity ON transaction.entity = entity.id "
			+ "LEFT JOIN transaction_type ON transaction.transaction_type=transaction_type.type_id"
			+ "WHERE transaction_id=?";
	
}