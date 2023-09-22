package query;

public interface UnitQuery {

	String FIND_UNITS="SELECT * FROM unit";
	
	String FIND_UNIT="SELECT * FROM unit where unit_id=?";
	
	String CREATE_UNIT="INSERT INTO unit(unit) VALUES(?)";
	
	String UPDATE_UNIT="UPDATE unit SET unit=? WHERE unit_id=?";
	
	String DELETE_UNIT="DELETE FROM unit WHERE unit_id=?";
	
	String FIND_UNIT_ID="SELECT unit_id FROM unit WHERE unit = ?";
	
	String GET_LAST_ROW_ID="SELECT unit_id FROM unit WHERE unit_id=(select max(unit_id) from unit)";
}
