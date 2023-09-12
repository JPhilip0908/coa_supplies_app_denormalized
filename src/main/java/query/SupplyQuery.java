package query;

public interface SupplyQuery {
	
	String VIEW_SUPPLIES_AND_CONSUMED="SELECT "
			+ "supply_id, "
			+ "name, "
			+ "description, "
			+ "unit.unit, "
			+ "quantity, "
			+ "(SELECT SUM(quantity) FROM transaction WHERE transaction.supply= supply.supply_id AND transaction.transaction_type=2) AS consumed "
			+ "FROM supply LEFT JOIN unit ON supply.unit=unit.unit";

	String VIEW_SUPPLIES="SELECT "
			+ "supply_id, "
			+ "name, "
			+ "description, "
			+ "unit.unit, "
			+ "quantity "
			+ "FROM supply LEFT JOIN unit ON supply.unit=unit.unit";
}
