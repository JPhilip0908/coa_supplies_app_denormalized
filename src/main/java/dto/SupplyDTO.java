package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplyDTO {
	private int supplyId;
	private String name;
	private String description;
	private String unit;
	private int consumed;
	private int quantity;

	public SupplyDTO(int supplyId, String name, String description, String unit,  int quantity) {
		this.supplyId = supplyId;
		this.name = name;
		this.description = description;
		this.unit = unit;
		this.quantity = quantity;
	}
	
		
}
