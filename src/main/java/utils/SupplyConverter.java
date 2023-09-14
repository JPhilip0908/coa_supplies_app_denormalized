package utils;

import dto.SupplyDTO;
import model.Supply;
import model.Unit;

public class SupplyConverter {
	
	
	public static  SupplyDTO toDTO(Supply supply, Unit unit) {
		return new SupplyDTO(
				supply.getSupplyId(),
				supply.getName(),
				unit.getUnit(),
				supply.getDescription(),
				supply.getQuantity());
	}
	
	public static  SupplyDTO toDTO(Supply supply, Unit unit,int consumed) {
		return new SupplyDTO(
				supply.getSupplyId(),
				supply.getName(),
				unit.getUnit(),
				supply.getDescription(),
				supply.getQuantity(),
				consumed);
	}
	
}
