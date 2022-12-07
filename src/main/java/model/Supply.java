package model;


import lombok.*;

@Data
public class Supply {

	private int itemNo;
	
	@Getter(AccessLevel.NONE)
	@Setter(AccessLevel.NONE)
	private Item item;
	
	private int quantityAdded;
	private int quantityConsumed;
	
	
	public Supply() {
		item=new Item();
	}
	
	public Supply(int itemNo, String itemName, String unit, int quantity) {
		this.itemNo=itemNo;
		item=new Item(itemName,unit,quantity);
	}

	public Supply(int itemNo, String itemName,String unit, int quantityAdded, int quantityConsumed,int remainingQuantity) {
		
		this.itemNo = itemNo;
		item=new Item(itemName,unit,remainingQuantity);
		this.quantityAdded = quantityAdded;
		this.quantityConsumed = quantityConsumed;
		
	}

	

	public String getItemName() {
		return item.getItemName();
	}

	public void setItemName(String itemName) {
		this.item.setItemName(itemName);
	}

	public String getUnit() {
		return item.getUnit();
	}

	public void setUnit(String unit) {
		this.item.setUnit(unit);
	}

	public int getRemainingQuantity() {
		return item.getQuantity();
	}

	public void setRemainingQuantity(int remainingQuantity) {
		this.item.setQuantity(remainingQuantity);
	}
	
	
	
}