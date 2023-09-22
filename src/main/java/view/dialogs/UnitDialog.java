package view.dialogs;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import net.miginfocom.swing.MigLayout;
import view.MainView;
import view.buttons.CustomButton;
import view.combobox.CustomComboBox;
import view.components.FormHeader;
import view.functions.DigitOnlyFormat;
import view.functions.DragListener;

public class UnitDialog extends JDialog{
	private MigLayout layout;
	private JPanel panel;
	private JPanel inputPanel, buttonPanel;
	private FormHeader header;
	private JTextField txtID, txtUnit;
	private CustomButton btnSave;
	private DragListener drag;
	
	public UnitDialog(MainView mainView) {
		
		
		init();
		initComponents();
		
	}
	


	public void init() {
		drag=new DragListener();
		addMouseListener(drag);
		addMouseMotionListener(drag);
		setModal(true);
		setSize(340,209);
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
		inputPanel.setLayout(new MigLayout("fillx", "[330,grow]", "[][]"));
		
		txtID = new JTextField();
		txtID.setHorizontalAlignment(SwingConstants.CENTER);
		txtID.setPreferredSize(new Dimension(150,50));
		txtID.setFocusable(false);
		txtID.setOpaque(false);
		txtID.setEditable(false);
		txtID.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, new Color(128, 0, 0)), "Unit ID", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtID.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtID, "cell 0 0,growx,aligny center");
		
		
		txtUnit = new JTextField();
		txtUnit.setPreferredSize(new Dimension(150,50));
		txtUnit.setOpaque(false);
		txtUnit.setColumns(10);
		txtUnit.setFocusable(true);
		txtUnit.setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0,new Color(128, 0, 0)), "Unit", TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));
		txtUnit.setFont(new Font("Verdana", Font.PLAIN, 16));
		inputPanel.add(txtUnit, "cell 0 1,growx,aligny center");
			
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



	public JTextField getTxtID() {
		return txtID;
	}



	public JTextField getTxtUnit() {
		return txtUnit;
	}



	public CustomButton getBtnSave() {
		return btnSave;
	}



	public FormHeader getHeader() {
		return header;
	}

	
	
}
