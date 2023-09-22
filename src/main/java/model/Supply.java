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

	
}