package model;

import lombok.*;

@Data
public class Transaction {

	private int transID;
	
	@Getter(AccessLevel.NONE)
	@Setter(AccessLevel.NONE)
	private Item item;

	
	private int itemNo;
	
	private int day;
	private int month;
	private int year;
	private String date;
	private String action;
	private String entity;
	
	public Transaction() {
		item=new Item();
	}
	
	public Transaction(int transID,int itemNo, String itemName,String unit,String action, int quantity,String date, String entity) {
		
		this.transID=transID;	
		this.itemNo=itemNo;
		item=new Item(itemName,unit,quantity);
		this.action=action;
		this.date=date;
		this.entity=entity;
		
	}
	
	public Transaction(int itemNo, String itemName,String unit,String action, int quantity, int month, int year) {
		
		this.itemNo=itemNo;
		item=new Item(itemName,unit,quantity);
		this.action=action;
		this.month=month;
		this.year=year;
		
	}
	
	public Transaction(int itemNo, String itemName,String unit, int quantity) {
			
			this.itemNo=itemNo;
			item=new Item(itemName,unit,quantity);
			
			
		}
	
	public Transaction(int transID,int itemNo, String itemName,String unit,String action, int quantity,int day, int month, int year, String entity) {
		this.transID=transID;	
		this.itemNo=itemNo;
		item=new Item(itemName,unit,quantity);
		this.action=action;
		this.day=day;
		this.month=month;
		this.year=year;
		this.entity=entity;
		
	}


	public int getQuantity() {
		return item.getQuantity();
	}

	public void setQuantity(int quantity) {
		this.item.setQuantity(quantity);
	}

	public String getUnit() {
		return item.getUnit();
	}

	public void setUnit(String unit) {
		this.item.setUnit(unit);
	}

	public String getItemName() {
		return item.getItemName();
	}

	public void setItemName(String itemName) {
		this.item.setItemName(itemName);
	}

	
}
