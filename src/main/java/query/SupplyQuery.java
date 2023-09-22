package query;

public interface SupplyQuery {
	
	String VIEW_SUPPLIES="SELECT "
			+ "supply_id, "
			+ "name, "
			+ "description, "
			+ "unit.unit, "
			+ "quantity, "
			+ "(SELECT SUM(quantity) FROM transaction WHERE transaction.supply= supply.supply_id AND transaction.transaction_type=2) AS consumed "
			+ "FROM supply LEFT JOIN unit ON supply.unit=unit.unit_id";

	
	String SEARCH_SUPPLY="SELECT supply_id,name, "
			+ "description, "
			+ "unit.unit,"
			+ "quantity FROM supply  "
			+ "LEFT JOIN unit ON supply.unit=unit.unit_id "
			+ "WHERE supply_id=?";
	
	
	String CREATE_SUPPLY="INSERT INTO supply(name,description,unit,quantity) VALUES (?, ?, ?, ?)";
	
	String UPDATE_SUPPLY="UPDATE supply SET name=?,"
			+ " description=?,"
			+ " unit=?,"
			+ " quantity=?"
			+ " WHERE supply_id=?";
	
	String DELETE_SUPPLY="DELETE FROM supply WHERE supply_id=?";
	
	String GET_LAST_ROW_ID="SELECT supply_id FROM supply WHERE supply_id=(select max(supply_id) from supply)";
	
	
}