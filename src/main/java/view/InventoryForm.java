package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import model.interfaces.GUIMethod;
import net.miginfocom.swing.MigLayout;

import view.buttons.CustomButton;
import view.components.FormHeader;
import view.components.TablePanel;
import view.functions.DragListener;

public class InventoryForm extends JDialog implements GUIMethod {
	
	private MigLayout layout;
	private FormHeader header;
	private JPanel panel,buttonPanel;
	private DefaultTableModel tableModel;
	private TablePanel tablePanel;
	private CustomButton btnNewItem, btnDelete, btnUpdate, btnPrint,
	btnAdd,btnRequest;
	private JPopupMenu popUp,popBackup;
	private JMenuItem printReport, printLog,backup,restore;
	private CustomButton btnBackup;
	private DragListener drag;
	
	public InventoryForm() {
		init();
		initComponents();
	}

	
	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setUndecorated(true);
		setSize(850,500);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		
	
	}

	
	public void initComponents() {
		layout=new MigLayout("fill", "0[grow]0", "0[][][]0");
		
		panel = new JPanel();
		panel.setLayout(layout);
		getContentPane().add(panel);
		
		header=new FormHeader();
		header.setBackground(new Color(0, 80, 181));
		panel.add(header,"cell 0 0, width 99%");
		
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new MigLayout("", "20[left][left][]50[][right]20[right]20[right]20[right]", "[40]"));
		
		btnAdd=new CustomButton();
		btnAdd.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnAdd.setText("Add Supply");
		buttonPanel.add(btnAdd,"cell 0 0,width 100!,alignx left,height 30!");
		
		btnRequest=new CustomButton();
		btnRequest.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnRequest.setText("Request Supply");
		buttonPanel.add(btnRequest,"cell 1 0,width 120!,alignx left,height 30!");
		
		btnBackup = new CustomButton();
		btnBackup.setText("Backup & Restore");
		btnBackup.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnBackup, "cell 2 0,width 130!,alignx left,height 30!");
		
		popBackup=new JPopupMenu();
		
		backup=new JMenuItem();
		backup.setText("Backup Database");
		
		restore=new JMenuItem();
		restore.setText("Restore Database");
		popBackup.add(backup);
		popBackup.add(restore);
		
		btnPrint=new CustomButton();
		btnPrint.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnPrint.setText("Print...");
		
		popUp=new JPopupMenu();
		
		printReport=new JMenuItem();
		printReport.setText("Print Inventory Report");
		
		printLog=new JMenuItem();
		printLog.setText("Print Inventory Logs");
		popUp.add(printReport);
		popUp.add(printLog);
		
		
		
		buttonPanel.add(btnPrint,"cell 3 0,width 90!,alignx right,height 30!");
		
		btnNewItem=new CustomButton();
		btnNewItem.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnNewItem.setText("New Item");
		buttonPanel.add(btnNewItem,"cell 4 0,width 90!,alignx right,height 30!");
		
		btnUpdate = new CustomButton();
		btnUpdate.setEnabled(false);
		btnUpdate.setText("Update");
		btnUpdate.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnUpdate,"cell 5 0,width 90!,alignx right,height 30!");
		
		btnDelete = new CustomButton();
		btnDelete.setEnabled(false);
		btnDelete.setText("Delete");
		btnDelete.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnDelete,"cell 6 0,width 90!,alignx right,height 30!");
		
		panel.add(buttonPanel, "cell 0 1,growx,height 50!");
		
		tablePanel=new TablePanel();
		
		tableModel=new DefaultTableModel(new Object[][] {},new String[] {"No",
				"Item", "Unit", "Quantity Purchased", "Quantity Consumed", "Remaining Quantity"
		}) {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			boolean[] editable=new boolean[] {
					false,false,false ,false,false,false
			};
			public boolean isCellEditable(int row,int col) {
				return editable[col];
			}
		};
		
		tablePanel.getTable().setModel(tableModel);
		tablePanel.getTable().getColumnModel().getColumn(0).setPreferredWidth(50);	
		tablePanel.getTable().getColumnModel().getColumn(1).setPreferredWidth(300);	
		
		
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
		for(int i=3;i<tablePanel.getTable().getColumnCount();i++) tablePanel.getTable().getColumnModel().getColumn(i).setPreferredWidth(150);
		
		
		panel.add(tablePanel,"cell 0 2,alignx center, width 800!");
		
	}
	
	public JPopupMenu getPopUp() {
		return popUp;
	}


	public void setPopUp(JPopupMenu popUp) {
		this.popUp = popUp;
	}


	public DefaultTableModel getTableModel() {
		return tableModel;
	}
	public FormHeader getHeader() {
		return header;
	}

	public CustomButton getBtnAdd() {
		return btnAdd;
	}
 
	
	
	public CustomButton getBtnNewItem() {
		return btnNewItem;
	}


	public CustomButton getBtnRequest() {
		return btnRequest;
	}


	public CustomButton getBtnDelete() {
		return btnDelete;
	}

	
	public TablePanel getTablePanel() {
		return tablePanel;
	}



	public CustomButton getBtnUpdate() {
		return btnUpdate;
	}

	

	public CustomButton getBtnPrint() {
		return btnPrint;
	}


	public JMenuItem getPrintReport() {
		return printReport;
	}

	public JMenuItem getPrintLog() {
		return printLog;
	}


	public JPopupMenu getPopBackup() {
		return popBackup;
	}


	public JMenuItem getBackup() {
		return backup;
	}


	public JMenuItem getRestore() {
		return restore;
	}


	public CustomButton getBtnBackup() {
		return btnBackup;
	}
	
	
	
	
}
