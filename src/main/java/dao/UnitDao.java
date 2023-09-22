package dao;

import java.util.List;

import model.Unit;

public interface UnitDao {
	List<Unit> findAll();
	
	Unit findById(int id);
	
	void save(Unit unit);
	
	void update(Unit unit);
	
	void delete(int id);
	
	int findId(String unit);
	
	int getLastRowId();
}
