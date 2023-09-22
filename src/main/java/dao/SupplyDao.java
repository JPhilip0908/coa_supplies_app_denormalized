package dao;

import java.util.List;

import dto.SupplyDTO;
import model.Supply;

public interface SupplyDao {

	
	List<SupplyDTO> findAll();
	
	Supply findById(int id);
	
	void save(Supply supply);
	
	void update(Supply supply);
	
	void delete(int id);
	
	int getLastRowId();
	
}
