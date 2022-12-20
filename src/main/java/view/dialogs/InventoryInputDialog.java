package view.dialogs;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import view.combobox.*;
import model.interfaces.GUIMethod;
import net.miginfocom.swing.MigLayout;
import view.InventoryForm;
import view.buttons.CustomButton;
import view.components.FormHeader;
import view.functions.DigitOnlyFormat;
import view.functions.DragListener;

import java.awt.*;
import javax.swing.border.EmptyBorder;

public class InventoryInputDialog extends JDialog implements GUIMethod {
	
	private MigLayout layout;
	private JPanel panel;
	private JPanel inputPanel, buttonPanel;
	private FormHeader header;
	private JTextField txtID, txtItem, txtRemaining, txtAdded, txtConsumed;
	private CustomComboBox<String> cbxUnit;
	private DefaultComboBoxModel<String> cbxMUnit;
	private CustomButton btnSave;
	private InventoryForm frmInventory;
	private DefaultTableModel tableModel;
	private String action;
	private DragListener drag;
	
	public InventoryInputDialog(InventoryForm frmInventory) {
		this.frmInventory=frmInventory;
		this.tableModel=frmInventory.getTableModel();
		
		init();
		initComponents();
		
	}
	

	@Override
	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setModal(true);
		setSize(340,450);
		setUndecorated(true);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		getContentPane().setBackground(new Color(255, 255, 255));
		getRootPane().setBorder(new MatteBorder(1,1,1,1,new Color(0,81,181)));
		
	}

	@Override
	public void initComponents() {
		layout=new MigLayout("fillx", "0[]0", "0[]0[]0[grow]0");
		
		panel= new JPanel();
		panel.setOpaque(false);
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setLayout(layout);
		getContentPane().add(panel);
		
		header=new FormHeader();
		header.setBackground(new Color(0, 80, 181));
		panel.add(header,"cell 0 0,width 100%");
		
		inputPanel = new JPanel();
		inputPanel.setOpaque(false);
		inputPanel.setLayout(new MigLayout("fillx", "[330,grow]", "[][][][][][]"));
		
		txtID = new JTextField();
		txtID.setHorizontalAlignment(SwingConstants.CENTER);
		txtID.setPreferredSize(new Dimension(150,50));
		txtID.setFocusable(false);
		txtID.setOpaque(false);
		txtID.setEditable(false);
		txtID.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Item No", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtID.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtID, "cell 0 0,growx,aligny center");
		
		
		txtItem = new JTextField();
		txtItem.setPreferredSize(new Dimension(150,50));
		txtItem.setOpaque(false);
		txtItem.setColumns(10);
		txtItem.setFocusable(true);
		txtItem.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Item", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtItem.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtItem, "cell 0 1,growx,aligny center");
		
		
	
		cbxMUnit=new DefaultComboBoxModel<>();
		cbxUnit=new CustomComboBox<>();
		cbxUnit.setOpaque(false);
		cbxUnit.setPreferredSize(new Dimension(150,50));
		cbxUnit.setFont(new Font("Verdana", Font.PLAIN, 12));
		cbxUnit.setLabeText("Unit");

		
		inputPanel.add(cbxUnit, "cell 0 2,grow");
		
		txtAdded = new JTextField();
		txtAdded.setPreferredSize(new Dimension(150, 50));
		txtAdded.setOpaque(false);
		txtAdded.setHorizontalAlignment(SwingConstants.CENTER);
		txtAdded.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtAdded.setColumns(10);
		txtAdded.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Quantity Added", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtAdded.addKeyListener(new DigitOnlyFormat());
		inputPanel.add(txtAdded, "cell 0 3,growx");
		
		txtConsumed = new JTextField();
		txtConsumed.setPreferredSize(new Dimension(150, 50));
		txtConsumed.setOpaque(false);
		txtConsumed.setHorizontalAlignment(SwingConstants.CENTER);
		txtConsumed.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtConsumed.setColumns(10);
		txtConsumed.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Quantity Consumed", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtConsumed.addKeyListener(new DigitOnlyFormat());
		inputPanel.add(txtConsumed, "cell 0 4,growx");
		
		txtRemaining = new JTextField();
		txtRemaining.setPreferredSize(new Dimension(150, 50));
		txtRemaining.setOpaque(false);
		txtRemaining.setHorizontalAlignment(SwingConstants.CENTER);
		txtRemaining.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtRemaining.setColumns(10);
		txtRemaining.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Remaining Quantity", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtRemaining.addKeyListener(new DigitOnlyFormat());
		inputPanel.add(txtRemaining, "cell 0 5,growx");
		
		panel.add(inputPanel, "cell 0 1");
		
		buttonPanel = new JPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.setLayout(new MigLayout("", "0[grow,fill]0", "0[grow,fill]0"));
		btnSave=new CustomButton();
		btnSave.setText("Save");
		btnSave.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnSave,"cell 0 0,width 90!,alignx center,height 50!");
		
		panel.add(buttonPanel, "cell 0 2, width 100%");
		
	}


	public FormHeader getHeader() {
		return header;
	}


	public JTextField getTxtID() {
		return txtID;
	}


	public JTextField getTxtItem() {
		return txtItem;
	}


	public JTextField getTxtRemaining() {
		return txtRemaining;
	}


	public JTextField getTxtAdded() {
		return txtAdded;
	}


	public JTextField getTxtConsumed() {
		return txtConsumed;
	}


	public JComboBox<String> getCbxUnit() {
		return cbxUnit;
	}


	public DefaultComboBoxModel<String> getCbxMUnit() {
		return cbxMUnit;
	}


	public CustomButton getBtnSave() {
		return btnSave;
	}


	public DefaultTableModel getTableModel() {
		return tableModel;
	}
	
	public void setAction(String action) {
		this.action=action;
	}
	
	public String getAction() {
		return action;
	}
}
