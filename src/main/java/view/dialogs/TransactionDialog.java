package view.dialogs;

import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.*;
import model.interfaces.GUIMethod;
import net.miginfocom.swing.MigLayout;
import view.InventoryForm;
import view.buttons.CustomButton;
import view.components.FormHeader;
import view.components.SelectAllHeader;
import view.components.TablePanel;
import view.components.TransactionTablePanel;
import view.customtablemodel.CustomTableModel;
import view.functions.DragListener;
import view.functions.HintTextField;
import view.scrollbar.ScrollBarCustom;

public class TransactionDialog extends JDialog implements GUIMethod {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel panel, buttonPanel,tablePanel,searchPanel;
	private MigLayout layout;
	private FormHeader header;
	private InventoryForm frmInventory;
	private DefaultTableModel tableModel,inventoryTableModel;
	private CustomButton btnChoose;
	private HintTextField txtSearch;
	//private JTextField txtSearch;
	private JScrollPane scrollPane;
	private JTable table;
	private DragListener drag;
	

	public TransactionDialog( InventoryForm frmInventory) {
		
		this.frmInventory=frmInventory;
		this.inventoryTableModel=frmInventory.getTableModel();
		
		init();
		initComponents();
		
	}

	
	@Override
	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setModal(true);
		setUndecorated(true);
		setSize(765,500);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		
	}

	@Override
	public void initComponents() {
		layout=new MigLayout("fillx", "0[grow]0", "0[][center][]");
		
		panel = new JPanel();
		panel.setLayout(layout);
		getContentPane().add(panel);
		
		header=new FormHeader();
		header.setBackground(new Color(0, 80, 181));
		panel.add(header,"cell 0 0,width 100%");
		
		searchPanel=new JPanel();
		searchPanel.setLayout(new MigLayout("", "[754.00]", "[]"));
		
		txtSearch = new HintTextField("Enter item here....");
		//txtSearch=new JTextField();
		txtSearch.setBorder(new MatteBorder(0, 0, 2, 0, (Color) new Color(27, 81, 148)));
		txtSearch.setHorizontalAlignment(SwingConstants.LEFT);
		txtSearch.setPreferredSize(new Dimension(100,200));
		txtSearch.setOpaque(false);
		txtSearch.setFont(new Font("Verdana", Font.PLAIN, 12));
		txtSearch.setToolTipText("");
		txtSearch.setColumns(30);
		searchPanel.add(txtSearch,"cell 0 0,alignx center");
		panel.add(searchPanel,"cell 0 1,width 100%,alignx center,height 50!,aligny center");
		
		tablePanel=new JPanel();
		scrollPane = new JScrollPane();
		
		ScrollBarCustom scrollV=new ScrollBarCustom();
		scrollV.setOrientation(JScrollBar.VERTICAL);
		scrollPane.setVerticalScrollBar(scrollV);
		ScrollBarCustom scrollH=new ScrollBarCustom();
		scrollH.setOrientation(JScrollBar.HORIZONTAL);
		scrollPane.setHorizontalScrollBar(scrollH);
		
		tableModel=new CustomTableModel(new Object[][] {},new Object [] {"","No",
				"Item", "Unit", "Remaining Quantity"});
		tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.X_AXIS));
		
		table = new JTable(tableModel) {
		
				private static final long serialVersionUID = 1L;
		      
			public Component prepareRenderer(TableCellRenderer renderer,int row,int column) {
				Component comp=super.prepareRenderer(renderer, row, column);
				Color alternateColor =new Color(160,160,160);
				Color whiteColor=Color.WHITE;
				
				
				if(!comp.getBackground().equals(getSelectionBackground())) {
					Color bg=(row%2==0?whiteColor:alternateColor);
					
					comp.setBackground(bg);
					
					bg=null;
				}
				return comp;
			}
			
		};
		
		
		table.getColumnModel().getColumn(0).setPreferredWidth(100);	
		table.getColumnModel().getColumn(1).setPreferredWidth(50);	
		table.getColumnModel().getColumn(2).setPreferredWidth(300);	
		
		DefaultTableCellRenderer[] alignment=new DefaultTableCellRenderer[3];
		alignment[0]=new DefaultTableCellRenderer();
		alignment[0].setHorizontalAlignment(SwingConstants.CENTER);
	
		alignment[1]=new DefaultTableCellRenderer();
		alignment[1].setHorizontalAlignment(SwingConstants.LEFT);
		
		alignment[2]=new DefaultTableCellRenderer();
		alignment[2].setHorizontalAlignment(SwingConstants.RIGHT);
		
		table.getColumnModel().getColumn(1).setCellRenderer(alignment[1]);
		for(int i=1;i<table.getColumnCount();i++) {
			if(i!=2)
			table.getColumnModel().getColumn(i).setCellRenderer(alignment[0]);
			else continue;
			}
		for(int i=3;i<table.getColumnCount();i++) table.getColumnModel().getColumn(i).setPreferredWidth(150);
		table.setAutoCreateRowSorter(true);
        table.setPreferredScrollableViewportSize(new Dimension(320, 160));
        
        
       
	
		table.setSelectionForeground(Color.WHITE);
		table.setShowVerticalLines(false);
		table.setShowHorizontalLines(false);
		table.setSelectionBackground(new Color(0,0,128));
		table.setOpaque(false);
		table.setBorder(new EmptyBorder(0,0,0,0));
		table.setBackground(Color.GRAY);
		table.setBorder(null);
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
		TableColumn tc = table.getColumnModel().getColumn(0);
	    tc.setHeaderRenderer(new SelectAllHeader(new JCheckBox("Select All"),table,0));
		table.getTableHeader().setDefaultRenderer(render);
		table.getTableHeader().setReorderingAllowed(false);
		
	    
		scrollPane.setViewportView(table);
		scrollPane.setOpaque(false);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,10,30));
	
		tablePanel.add(scrollPane);	    
		panel.add(tablePanel,"cell 0 2,alignx center,height 100%,width 760!");
		
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new CardLayout(10, 10));
		
		btnChoose=new CustomButton();
		btnChoose.setEnabled(false);
		btnChoose.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnChoose.setText("Choose");
		buttonPanel.add(btnChoose);
		
	   
		panel.add(buttonPanel,"cell 0 3,alignx center, height 50!, width 100%");
	}

	public HintTextField getTxtSearch() {
		return txtSearch;
	}
	
//	public JTextField getTxtSearch() {
//		return txtSearch;
//	}

	public FormHeader getHeader() {
		return header;
	}

	public DefaultTableModel getTableModel() {
		return tableModel;
	}
	
	public CustomButton getBtnChoose() {
		return btnChoose;
	}

	
//	public TransactionTablePanel getTablePanel() {
//		return tablePanel;
//	}


	
	
	public InventoryForm getFrmInventory() {
		return frmInventory;
	}


	public JTable getTable() {
		return table;
	}


	public DefaultTableModel getInventoryTableModel() {
		return inventoryTableModel;
	}


	


	


	

	
}



