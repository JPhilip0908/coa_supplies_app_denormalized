package utils;


import java.util.List;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class TableCellAlignmentHelper {
	
	public static DefaultTableCellRenderer renderCell(int alignment) {
		DefaultTableCellRenderer renderer=new DefaultTableCellRenderer();
		renderer.setHorizontalAlignment(alignment);
		
		
	return renderer;	
	}
	
}
