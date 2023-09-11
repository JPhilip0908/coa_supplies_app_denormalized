package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Supply {
	
	private int supplyId;
	private int name;
	private int unit;
	private String description;
	private int quantity;
	
}