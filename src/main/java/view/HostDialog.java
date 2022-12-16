package view;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JDialog;
import javax.swing.JPanel;
import model.interfaces.GUIMethod;
import view.buttons.CustomButton;
import view.combobox.CustomComboBox;
import net.miginfocom.swing.MigLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;

public class HostDialog extends JDialog implements GUIMethod {
	
	private JPanel panel;
	private CustomComboBox<String> cbxHost;
	private DefaultComboBoxModel<String>cbxMHost;
	private CustomButton btnSelect;
	public HostDialog() {
		init();
		initComponents();
	}

	@Override
	public void init() {
		setSize(300,165);
		
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		getContentPane().setBackground(new Color(255, 255, 255));
		
	}

	@Override
	public void initComponents() {
		getContentPane().setLayout(new CardLayout(0, 0));
		panel=new JPanel();
		panel.setOpaque(false);
		panel.setLayout(new MigLayout("fillx", "10[100%]10", "0[100%]10"));
		
		cbxMHost=new DefaultComboBoxModel<>();
		cbxHost=new CustomComboBox<>();
		cbxHost.setLabeText("Choose Host");
		cbxHost.setFont(new Font("Verdana",Font.PLAIN,10));
		cbxHost.setOpaque(false);
		
		panel.add(cbxHost, "cell 0 0,alignx center, height 100%,width 100%");
		
		btnSelect=new CustomButton();
		btnSelect.setFont(new Font("Verdana", Font.PLAIN, 12));
		btnSelect.setText("Select");
		panel.add(btnSelect,"cell 0 1,width 50%,alignx center,height 30%");
		getContentPane().add(panel);
		
		
	}

	public CustomButton getBtnSelect() {
		return btnSelect;
	}

	public CustomComboBox<String> getCbxHost() {
		return cbxHost;
	}

	public DefaultComboBoxModel<String> getCbxMHost() {
		return cbxMHost;
	}
	
	


}