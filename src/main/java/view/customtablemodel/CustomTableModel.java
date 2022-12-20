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
        switch(colIndex) {
        case 0:
        	return Boolean.class;
        case 1:
        	return Integer.class;	
        case 4:
        	return Integer.class;
        default:
        	return super.getClass();
        	
        }
        
    }
	
	
	   

}
