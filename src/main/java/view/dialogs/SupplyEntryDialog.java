package view.dialogs;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import view.combobox.*;
import net.miginfocom.swing.MigLayout;
import view.MainView;
import view.buttons.CustomButton;
import view.components.FormHeader;
import view.functions.DigitOnlyFormat;
import view.functions.DragListener;

import java.awt.*;
import javax.swing.border.EmptyBorder;

public class SupplyEntryDialog extends JDialog{
	
	private MigLayout layout;
	private JPanel panel;
	private JPanel inputPanel, buttonPanel;
	private FormHeader header;
	private JTextField txtID, txtName, txtQuantity;
	private CustomComboBox<String> cbxUnit;
	private DefaultComboBoxModel<String> cbxMUnit;
	private CustomButton btnSave;
	private MainView mainView;
	private DefaultTableModel tableModel;
	private DragListener drag;
	private JTextField txtDescription;
	
	public SupplyEntryDialog(MainView mainView) {
		super(mainView,true);
		this.tableModel=mainView.getTableModel();
		
		init();
		initComponents();
		
	}
	


	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setModal(true);
		setSize(340,370);
		setUndecorated(true);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		getContentPane().setBackground(new Color(255, 255, 255));
		getRootPane().setBorder(new MatteBorder(1,1,1,1,new Color(0,81,181)));
		
	}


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
		inputPanel.setLayout(new MigLayout("fillx", "[330,grow]", "[][][][][]"));
		
		txtID = new JTextField();
		txtID.setHorizontalAlignment(SwingConstants.CENTER);
		txtID.setPreferredSize(new Dimension(150,50));
		txtID.setFocusable(false);
		txtID.setOpaque(false);
		txtID.setEditable(false);
		txtID.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, new Color(128, 0, 0)), "Supply ID", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtID.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtID, "cell 0 0,growx,aligny center");
		
		
		txtName = new JTextField();
		txtName.setPreferredSize(new Dimension(150,50));
		txtName.setOpaque(false);
		txtName.setColumns(10);
		txtName.setFocusable(true);
		txtName.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0,new Color(128, 0, 0)), "Name", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtName.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtName, "cell 0 1,growx,aligny center");
		
		
	
		cbxMUnit=new DefaultComboBoxModel<>();
		
		txtDescription = new JTextField();
		txtDescription.setPreferredSize(new Dimension(150, 50));
		txtDescription.setOpaque(false);
		txtDescription.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtDescription.setColumns(10);
		txtDescription.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, new Color(128, 0, 0)), "Description", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		inputPanel.add(txtDescription, "cell 0 2,growx");
		
		
		cbxUnit=new CustomComboBox<>();
		cbxUnit.setOpaque(false);
		cbxUnit.setPreferredSize(new Dimension(150,50));
		cbxUnit.setFont(new Font("Verdana", Font.PLAIN, 12));
		cbxUnit.setLabeText("Unit");

		
		inputPanel.add(cbxUnit, "cell 0 3,grow");
		
		panel.add(inputPanel, "cell 0 1");
		
		txtQuantity = new JTextField();
		txtQuantity.setPreferredSize(new Dimension(150, 50));
		txtQuantity.setOpaque(false);
		txtQuantity.setHorizontalAlignment(SwingConstants.CENTER);
		txtQuantity.setFont(new Font("Verdana", Font.PLAIN, 16));
		txtQuantity.setColumns(10);
		txtQuantity.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Quantity", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtQuantity.addKeyListener(new DigitOnlyFormat());
		inputPanel.add(txtQuantity, "cell 0 4,growx");
		
		buttonPanel = new JPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.setLayout(new MigLayout("", "0[grow,fill]0", "0[grow,fill]0"));
		btnSave=new CustomButton();
		btnSave.setText("Save");
		btnSave.setFont(new Font("Verdana", Font.PLAIN, 12));
		buttonPanel.add(btnSave,"cell 0 0,width 90!,alignx center,height 50!");
		
		panel.add(buttonPanel, "cell 0 2, width 100%");
		
	}






	public JTextField getTxtID() {
		return txtID;
	}



	public JTextField getTxtName() {
		return txtName;
	}



	public FormHeader getHeader() {
		return header;
	}



	public JTextField getTxtQuantity() {
		return txtQuantity;
	}



	public CustomComboBox<String> getCbxUnit() {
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



	public JTextField getTxtDescription() {
		return txtDescription;
	}


	
}
