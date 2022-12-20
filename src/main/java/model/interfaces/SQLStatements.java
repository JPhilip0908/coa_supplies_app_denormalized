package model.interfaces;

public interface SQLStatements {

	String CON_TBLSUPPLIES="SELECT * FROM tbl_supplies";
	
	String CON_TBLSUPPLIES_SORTEDBY_ITEMID="SELECT * FROM tbl_supplies ORDER BY item_id ASC";
	
	String CON_TBLUNIT="SELECT * FROM tbl_unit";
	
	String SEARCH_ITEM="SELECT * FROM tbl_supplies where item_id=?";
	
	String MAX_ITEMID="select * from tbl_supplies where item_id=(select max(item_id) from tbl_supplies)";
	
	String SAVE_ITEM="insert into tbl_supplies (item_id,item,unit,qty_added,qty_consumed,qty_remaining) values(?,?,?,?,?,?)";
	
	String DELETE_ITEM="delete from tbl_supplies where item_id=?";
	
	String UPDATE_ITEM="update tbl_supplies set item =?, unit=?, qty_added=?, qty_consumed=?, qty_remaining=? where item_id=?";
	
	String UPDATE_ITEMQUANTITY="update tbl_supplies set qty_added=?, qty_consumed=?, qty_remaining=? where item_id=?";
	
	String CON_TBLTRANSACTION="SELECT * FROM tbl_transaction";
	
	
	String SEARCH_TRANSACTIONMONTH="SELECT * FROM tbl_transaction where month=?";
	
	String MAX_TRANSNO="select * from tbl_transaction where trans_id=(select max(trans_id) from tbl_transaction)";
	
	String SEARCH_SUPPLIES="SELECT * FROM tbl_transaction where trans_id=?";
	
	String SEARCH_SUPPLIESVIATXTSEARCH="SELECT * FROM tbl_supplies where item like ?";
	
	String SAVE_SUPPLIES="insert into tbl_transaction (trans_id, item_id, item, unit,action, quantity, day,month,year, entity) values(?,?,?,?,?,?,?,?,?,?)";
	
	String DELETE_TRANSACTION="delete  from tbl_transaction where  not year=?";
}
