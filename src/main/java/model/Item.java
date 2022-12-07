package model;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data

public class Item {
	
	
	private String itemName;
	private String unit;
	private int quantity;
	
	public Item() {}

	public Item(String itemName, String unit, int quantity) {
		this.itemName = itemName;
		this.unit = unit;
		this.quantity = quantity;
	}
	
	
	}
