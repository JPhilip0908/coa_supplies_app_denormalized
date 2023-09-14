package dto;

public class SupplyDTO {
	private int supplyId;
	private String name;
	private String unit;
	private String description;
	private int consumed;
	private int quantity;
	
	
	public SupplyDTO() {
	}

	public SupplyDTO(int supplyId, String name, String description, String unit,  int quantity) {
		this.supplyId = supplyId;
		this.name = name;
		this.description = description;
		this.unit = unit;
		this.quantity = quantity;
	}
	
	public SupplyDTO(int supplyId, String name,  String description, String unit, int quantity, int consumed) {
		this.supplyId = supplyId;
		this.name = name;
		this.description = description;
		this.unit = unit;
		this.quantity = quantity;
		this.consumed=consumed;
	}
	
	

	public int getConsumed() {
		return consumed;
	}

	public void setConsumed(int consumed) {
		this.consumed = consumed;
	}

	public int getSupplyId() {
		return supplyId;
	}

	public void setSupplyId(int supplyId) {
		this.supplyId = supplyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
		
	
}
