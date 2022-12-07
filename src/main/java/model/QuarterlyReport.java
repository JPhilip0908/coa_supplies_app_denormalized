package model;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class QuarterlyReport <T> {
	
	@Setter(AccessLevel.NONE)
	@Getter(AccessLevel.NONE)
	private Transaction transaction;
	
	private T firstQtrAdded;
	private T secondQtrAdded;
	private T thirdQtrAdded;
	private T fourthQtrAdded;
	private T firstQtrConsumed;
	private T secondQtrConsumed;
	private T thirdQtrConsumed;
	private T fourthQtrConsumed;
	private T remainingQuantity;
	
	@Setter(AccessLevel.NONE)
	@Getter(AccessLevel.NONE)
	private int quantity;
	
	public QuarterlyReport() {
		this.transaction=new Transaction();
	}
	
	public QuarterlyReport(int itemNo, String itemName, String unit,String action,int  month, int year,T firstQtrAdded,T secondQtrAdded,T thirdQtrAdded,T fourthQtrAdded,
			T firstQtrConsumed,T secondQtrConsumed, T thirdQtrConsumed, T fourthQtrConsumed, int quantity) {
		
		this.transaction=new Transaction(itemNo, itemName,unit,action,quantity,month,year);
		
		this.firstQtrAdded=firstQtrAdded;
		this.secondQtrAdded=secondQtrAdded;
		this.thirdQtrAdded=thirdQtrAdded;
		this.fourthQtrAdded=fourthQtrAdded;
		this.firstQtrConsumed=firstQtrConsumed;
		this.secondQtrConsumed=secondQtrConsumed;
		this.thirdQtrConsumed=thirdQtrConsumed;
		this.fourthQtrConsumed=fourthQtrConsumed;
		this.remainingQuantity=remainingQuantity;
	}
	
	public QuarterlyReport(int itemNo, String itemName, String unit,T firstQtrAdded,T secondQtrAdded,T thirdQtrAdded,T fourthQtrAdded,
			T firstQtrConsumed,T secondQtrConsumed, T thirdQtrConsumed, T fourthQtrConsumed, int quantity) {
		
		this.transaction=new Transaction(itemNo, itemName,unit,quantity);
		
		this.firstQtrAdded=firstQtrAdded;
		this.secondQtrAdded=secondQtrAdded;
		this.thirdQtrAdded=thirdQtrAdded;
		this.fourthQtrAdded=fourthQtrAdded;
		this.firstQtrConsumed=firstQtrConsumed;
		this.secondQtrConsumed=secondQtrConsumed;
		this.thirdQtrConsumed=thirdQtrConsumed;
		this.fourthQtrConsumed=fourthQtrConsumed;
		this.remainingQuantity=remainingQuantity;
	}
	
	public int getItemNo() {
		return transaction.getItemNo();
	}
	
	public void setItemNo(int itemNo) {
		this.transaction.setItemNo(itemNo);
	}
	
	public String getItemName() {
		return transaction.getItemName();
	}
	
	public void setItemName(String itemName) {
		this.transaction.setItemName(itemName);
	}
	
	public String getUnit() {
		return transaction.getUnit();
	}
	
	public void setUnit(String unit) {
		this.transaction.setUnit(unit);
	}
	
	public String getAction() {
		return transaction.getAction();
	}
	
	public void setAction(String action) {
		this.transaction.setAction(action);
	}
	
	public int getQuantity() {
		return transaction.getQuantity();
	}
	
	public void setQuantity(int quantity) {
		this.transaction.setQuantity(quantity);
	}
	
	public int getMonth() {
		return transaction.getMonth();
	}
	
	public void setMonth(int month) {
		this.transaction.setMonth(month);
	}
	
	public int getYear() {
		return transaction.getYear();
	}
	
	public void setYear(int year) {
		this.transaction.setYear(year);
	}

	
	

	
	
}
