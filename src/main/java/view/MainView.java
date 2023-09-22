package view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import connection.DBConnection;
import controller.MainViewController;
import net.miginfocom.swing.MigLayout;
import view.buttons.CustomButton;
import view.components.panels.TablePanel;




public class MainView extends JFrame {
	
	private MigLayout layout;
	private JPanel panel,buttonPanel;
	private DefaultTableModel tableModel;
	private TablePanel tablePanel;
	private CustomButton btnNewItem, btnDelete, btnUpdate, btnPrint,
	btnAdd,btnRequest;
	private JPopupMenu popUp,popBackup;
	private JMenuItem printReport, printLog,backup,restore;
	private CustomButton btnBackup;
	private CustomButton btnHistory;

	
	public MainView() {
		init();
		initComponents();
			
	
	}
	
	public void init() {
			
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setPreferredSize(new Dimension(850,500));
		setIconImage(Toolkit.getDefaultToolkit().getImage(MainView.class.getResource("/icons/office-supplies.png")));
		pack(); 
		setLocationRelativeTo(null);
		
		
	}
	
	public void initComponents() {
		
		getContentPane().setLayout(new MigLayout("fillx", "0[grow,fill]0", "0[fill]0[grow,fill]0"));
		layout=new MigLayout("fillx", "[fill]", "[fill][fill][fill]");
		
	
		panel = new JPanel();
		
		panel.setLayout(layout);
		getContentPane().add(panel, "cell 0 1,alignx center,aligny center");
		
		
		
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new MigLayout("inset 10", "[grow][grow]30[grow][grow][grow]50[grow][grow][grow]", "[40]"));
		
		btnAdd=new CustomButton();
		btnAdd.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnAdd.setText("Add Supply");
		buttonPanel.add(btnAdd,"cell 0 0,width 100%,alignx left,height 60%");
		
		btnRequest=new CustomButton();
		btnRequest.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnRequest.setText("Request Supply");
		buttonPanel.add(btnRequest,"cell 1 0,width 100%,alignx left,height 60%");
		
		btnNewItem=new CustomButton();
		btnNewItem.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnNewItem.setText("New Item");
		buttonPanel.add(btnNewItem,"cell 2 0,width 100%,alignx right,height 60%");
		
		btnUpdate = new CustomButton();
		btnUpdate.setEnabled(false);
		btnUpdate.setText("Update");
		btnUpdate.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnUpdate,"cell 3 0,width 100%,alignx right,height 60%");
		
		btnDelete = new CustomButton();
		btnDelete.setEnabled(false);
		btnDelete.setText("Delete");
		btnDelete.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnDelete,"cell 4 0,width 100%,alignx right,height 60%");
		
		btnBackup = new CustomButton();
		btnBackup.setText("Backup & Restore");
		btnBackup.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnBackup, "cell 5 0,width 100%,alignx left,height 60%");
		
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
		
		
		
		buttonPanel.add(btnPrint,"cell 6 0,width 100%,alignx left,height 60%");
		
		btnHistory = new CustomButton();
		btnHistory.setText("History");
		btnHistory.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnHistory, "cell 7 0,width 100%,alignx left,height 60%");
		
		
		
		panel.add(buttonPanel, "cell 0 0,growx,height 10%, width 100%");
		
		tablePanel=new TablePanel();
		tablePanel.getScrollPane().setPreferredSize(new Dimension(0, 0));
		tablePanel.getTable().setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
		
		tableModel=new DefaultTableModel(new Object[][] {},new String[] {"Supply No.",
				"Supply","Description", "Unit", "Quantity", "Consumed"
		}) {
			
			/**
			 * 
			 */
			  @Override
	            public Class<?> getColumnClass(int colIndex) {
				  switch(colIndex) {
			        case 0,4,5:
			        	return Integer.class;
			        default:
			        	return super.getClass();
			        	
			        }
			  }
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
		tablePanel.getTable().getColumnModel().getColumn(1).setPreferredWidth(100);	
		tablePanel.getTable().getColumnModel().getColumn(2).setPreferredWidth(200);	
		tablePanel.getTable().setRowSorter(new TableRowSorter<TableModel>(tablePanel.getTable().getModel()));
		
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
		
		
		panel.add(tablePanel,"cell 0 1,growx, width 100%, height 100%");
		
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