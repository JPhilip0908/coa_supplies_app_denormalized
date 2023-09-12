package query;

public interface TransactionQuery {

	
	String CREATE_TRANSACTION="INSERT INTO transaction(supply,"
			+ "transaction_date, "
			+ "entity, "
			+ "quantity, "
			+ "transaction_type)"
			+ "VALUES(?,?,?,?,?)";
}
