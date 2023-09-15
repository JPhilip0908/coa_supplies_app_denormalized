package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Supply {
	
	private int supplyId;
	private String name;
	private String description;
	private int unit;
	private int quantity;
	
	public Supply(String name, String description, int unit, int quantity) {
		super();
		this.name = name;
		this.description = description;
		this.unit = unit;
		this.quantity = quantity;
	}
	
	
	
}