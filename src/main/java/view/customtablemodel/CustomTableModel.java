package view.customtablemodel;

import java.util.Vector;

import javax.swing.table.DefaultTableModel;

public class CustomTableModel extends DefaultTableModel{
	
	Object[] col;
	Object[][] data;
	
	public CustomTableModel(Object[][] data, Object[] col){
		super(data,col);
	}
	
	public Class<?> getColumnClass(int colIndex) {
        return colIndex==0? Boolean.class:super.getClass();
        
    }
	
	
	   

}
