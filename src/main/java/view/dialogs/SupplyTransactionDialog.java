package view.dialogs;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import net.miginfocom.swing.MigLayout;
import view.buttons.CustomButton;
import view.components.FormHeader;
import view.components.panels.SuppliesTablePanel;
import view.datechooser.DateChooser;
import view.functions.DragListener;


public class SupplyTransactionDialog extends JDialog{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel panel, infoPanel, buttonPanel;
	private MigLayout layout;
	private FormHeader header;
	private SupplyControlDialog dlgTransaction;
	private DefaultTableModel tableModel;
	private CustomButton btnAdd;
	private SuppliesTablePanel tablePanel;
	private JTextField txtDate,txtEntity;
	private DateChooser dateChooser;
	private DragListener drag;
	private JTextField txtTransID;
	
	public SupplyTransactionDialog() {init();
	initComponents();}
	
	public SupplyTransactionDialog(SupplyControlDialog dlgTransaction) {
		
		this.dlgTransaction=dlgTransaction;
		
		init();
		initComponents();
	}

	public static void main(String[] args) {
		new SupplyTransactionDialog().setVisible(true);
	}


	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setModal(true);
		setUndecorated(true);
		setSize(700,500);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		getRootPane().setBorder(new MatteBorder(1,1,1,1,new Color(0,81,181)));
	}

	public void initComponents() {
		layout=new MigLayout("fillx", "0[grow]0", "0[][center][]");
		
		panel = new JPanel();
		panel.setLayout(layout);
		getContentPane().add(panel);
		
		header=new FormHeader();
		header.setBackground(new Color(0, 80, 181));
		panel.add(header,"cell 0 0,width 100%");
		
		infoPanel=new JPanel();
		infoPanel.setOpaque(false);
		infoPanel.setLayout(new MigLayout("fillx", "[grow][][]", "[]"));
		

		
		dateChooser=new DateChooser();
		
		txtTransID = new JTextField();
		txtTransID.setBackground(SystemColor.text);
		txtTransID.setFocusable(false);
		txtTransID.setPreferredSize(new Dimension(150, 50));
		txtTransID.setOpaque(false);
		txtTransID.setHorizontalAlignment(SwingConstants.CENTER);
		txtTransID.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtTransID.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Transaction ID.", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana", Font.PLAIN, 12), new Color(0, 80, 181)));
		infoPanel.add(txtTransID, "cell 0 0,width 200!");
		
		txtDate = new JTextField();
		txtDate.setHorizontalAlignment(SwingConstants.CENTER);
		txtDate.setPreferredSize(new Dimension(150,50));
		txtDate.setFocusable(true);
		txtDate.setOpaque(false);
		txtDate.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Date(MM/DD/YYYY)", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana", Font.PLAIN, 12), new Color(0, 80, 181)));
		txtDate.setFont(new Font("Verdana", Font.PLAIN, 16));
		dateChooser.setTextRefernce(txtDate);
		infoPanel.add(txtDate, "flowx,cell 1 0,width 200!");
		
		
//		btnDate = new CustomButton();
//		btnDate.setText("...");
//		btnDate.setFont(new Font("Verdana", Font.PLAIN, 12));
//		btnDate.setEnabled(false);
//		infoPanel.add(btnDate, "cell 1 0, width 100!");
		
		txtEntity = new JTextField();
		txtEntity.setPreferredSize(new Dimension(150, 50));
		txtEntity.setOpaque(false);
		txtEntity.setHorizontalAlignment(SwingConstants.CENTER);
		txtEntity.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtEntity.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Supplier/Requested by", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana", Font.PLAIN, 12), new Color(0, 80, 181)));
		infoPanel.add(txtEntity, "cell 2 0,width 200!");
		
		panel.add(infoPanel,"cell 0 1,alignx center");
		
		
		
		tablePanel=new SuppliesTablePanel();
		tablePanel.getTable().setFocusCycleRoot(true);
		tablePanel.getTable().setFocusTraversalPolicyProvider(true);
		tablePanel.getTable().setFocusable(true);
		
		
		tableModel=new DefaultTableModel(new Object[][] {},new Object [] {"No",
				"Item", "Description", "Unit", "Quantity"}) {
			
			/**
					 * 
					 */
					private static final long serialVersionUID = 1L;
			public Class<?> getColumnClass(int colIndex) {
		        return colIndex==4? Integer.class:super.getClass();
		        
		    }
			
			boolean[] editable=new boolean[] {
					false,false,false ,true
			};
			public boolean isCellEditable(int row,int col) {
				return editable[col];
			}
			
			
		};
		
		tablePanel.getTable().setModel(tableModel);
		tablePanel.getTable().getColumnModel().getColumn(0).setPreferredWidth(50);	
		tablePanel.getTable().getColumnModel().getColumn(1).setPreferredWidth(200);	
		tablePanel.getTable().getColumnModel().getColumn(2).setPreferredWidth(200);
		tablePanel.getTable().getColumnModel().getColumn(3).setPreferredWidth(100);	
		tablePanel.getTable().getColumnModel().getColumn(4).setPreferredWidth(100);	
		
		
		DefaultTableCellRenderer[] alignment=new DefaultTableCellRenderer[3];
		alignment[0]=new DefaultTableCellRenderer();
		alignment[0].setHorizontalAlignment(SwingConstants.CENTER);
	
		alignment[1]=new DefaultTableCellRenderer();
		alignment[1].setHorizontalAlignment(SwingConstants.LEFT);
		
		alignment[2]=new DefaultTableCellRenderer();
		alignment[2].setHorizontalAlignment(SwingConstants.RIGHT);
		
		tablePanel.getTable().getColumnModel().getColumn(1).setCellRenderer(alignment[1]);
		for(int i=0;i<tablePanel.getTable().getColumnCount();i++) {
			if(i!=1)
			tablePanel.getTable().getColumnModel().getColumn(i).setCellRenderer(alignment[0]);
			else continue;
			}
		//for(int i=3;i<tablePanel.getTable().getColumnCount();i++) tablePanel.getTable().getColumnModel().getColumn(i).setPreferredWidth(150);
		
		
		 
		panel.add(tablePanel,"cell 0 2,alignx center, width 650!");
		
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new CardLayout(10, 10));
		
		btnAdd=new CustomButton();
		btnAdd.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnAdd.setEnabled(false);
		btnAdd.setText("Add Supply");
		buttonPanel.add(btnAdd);
		
		panel.add(buttonPanel,"cell 0 3,alignx center, height 50!, width 100%");
		
		
	}

	public FormHeader getHeader() {
		return header;
	}

	public void setHeader(FormHeader header) {
		this.header = header;
	}

	public CustomButton getBtnAdd() {
		return btnAdd;
	}

	public void setBtnAdd(CustomButton btnAdd) {
		this.btnAdd = btnAdd;
	}

	public SuppliesTablePanel getTablePanel() {
		return tablePanel;
	}

	public DefaultTableModel getTableModel() {
		return tableModel;
	}

	
	public JTextField getTxtDate() {
		return txtDate;
	}

	
	public JTextField getTxtEntity() {
		return txtEntity;
	}


	public SupplyControlDialog getDlgTransaction() {
		return dlgTransaction;
	}

	public JTextField getTxtTransID() {
		return txtTransID;
	}



	public DateChooser getDateChooser() {
		return dateChooser;
	}



	public void setDateChooser(DateChooser dateChooser) {
		this.dateChooser = dateChooser;
	}
	
}
