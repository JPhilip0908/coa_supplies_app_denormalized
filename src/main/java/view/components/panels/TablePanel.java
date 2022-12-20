package view.components.panels;


import javax.swing.table.*;

import model.interfaces.GUIMethod;
import view.scrollbar.ScrollBarCustom;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import net.miginfocom.swing.MigLayout;

public class TablePanel extends JPanel implements GUIMethod {
	

	private static final long serialVersionUID = 1L;
	private JScrollPane scrollPane;
	private JTable table;

	public TablePanel() {
		init();
		initComponents();
		
		
	}

	public void init() {
		
	}


	
	public void initComponents() {
		
		scrollPane = new JScrollPane();
		
		ScrollBarCustom scrollV=new ScrollBarCustom();
		scrollV.setOrientation(JScrollBar.VERTICAL);
		scrollPane.setVerticalScrollBar(scrollV);
		ScrollBarCustom scrollH=new ScrollBarCustom();
		scrollH.setOrientation(JScrollBar.HORIZONTAL);
		scrollPane.setHorizontalScrollBar(scrollH);
		
		
		
		table = new JTable() {
		
		
		
				private static final long serialVersionUID = 1L;
		      
			public Component prepareRenderer(TableCellRenderer renderer,int row,int column) {
				Component comp=null;
				try {
				comp=super.prepareRenderer(renderer, row, column);
				
				Color alternateColor =new Color(160,160,160);
				Color whiteColor=Color.WHITE;
				
				
				if(!comp.getBackground().equals(getSelectionBackground())) {
					Color bg=(row%2==0?whiteColor:alternateColor);
					
					comp.setBackground(bg);
					
					bg=null;
				}
				}catch(NullPointerException e) {table.invalidate();}
				return comp;
				
			}
			
//			 public void changeSelection(final int row, final int column, boolean toggle, boolean extend)
//	            {
//	                super.changeSelection(row, column, toggle, extend);
//	                table.editCellAt(row, 0);
//	                table.transferFocus();
//	                table.setSurrendersFocusOnKeystroke(true);
//	           //     table.getEditorComponent().requestFocus();
//	                
//	            }
			
		};
		table.setPreferredScrollableViewportSize(new Dimension(0, 0));
		table.setAutoCreateRowSorter(true);
		table.setSelectionForeground(Color.WHITE);
		table.setShowVerticalLines(false);
		table.setShowHorizontalLines(false);
		table.setSelectionBackground(new Color(0,0,128));
		table.setOpaque(false);
		table.setBorder(new EmptyBorder(0,0,0,0));
		table.setShowGrid(false);
		table.setRowHeight(20);
		table.setRowMargin(0);
		table.setFocusable(false);
		table.setIntercellSpacing(new Dimension(0, 0));
		table.setPreferredSize(null);
		table.setFont(new Font("Verdana",Font.PLAIN,12));
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		
		@SuppressWarnings("serial")
		
		DefaultTableCellRenderer render=new DefaultTableCellRenderer() {
			
			@Override
			public Component getTableCellRendererComponent(JTable table,Object value,
					boolean isSelected, boolean hasFocus,int row, int column) {
				
				super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				
				setBorder(null);
				setFont(new Font("Verdana",Font.PLAIN,12));
				setBackground(new Color(0,80,181));
				setForeground(Color.WHITE);
				setPreferredSize(new Dimension(10,25));
				setHorizontalAlignment(SwingConstants.CENTER);
				return this;
			}
			
		};
		
		table.getTableHeader().setDefaultRenderer(render);
		table.getTableHeader().setReorderingAllowed(false);
		setLayout(new BorderLayout());
		
		scrollPane.setViewportView(table);
		scrollPane.setOpaque(false);
		scrollPane.setBorder(new EmptyBorder(0,0,0,0));
		
		add(scrollPane,BorderLayout.CENTER);
		
		
		
	}
	
	
	public JTable getTable() {
		return table;
	}

	public JScrollPane getScrollPane() {
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}
	

}
