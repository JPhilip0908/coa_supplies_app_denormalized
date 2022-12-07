package view.components;

import javax.swing.JPanel;

import model.interfaces.GUIMethod;
import net.miginfocom.swing.MigLayout;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Color;

public class FormHeader extends JPanel implements GUIMethod {

	private MigLayout layout;
	private JButton btnExit;
	
	public FormHeader() {
		setForeground(new Color(0, 80, 181));
		init();
		initComponents();
		
	
	
	

	}
	public void init() {
		layout=new MigLayout("filly", "[grow,trailing]", "[]");
		setLayout(layout);
		
	}
	public void initComponents() {
		ImageIcon icon=new ImageIcon(getClass().getResource("/icons/x.gif"));
		Image exitIcon=icon.getImage().getScaledInstance(24,24,Image.SCALE_SMOOTH);
		
		ImageIcon iconHover=new ImageIcon(getClass().getResource("/icons/xhover.gif"));
		Image exitIconHover=iconHover.getImage().getScaledInstance(24,24,Image.SCALE_DEFAULT);
		
		
		btnExit = new JButton();
		btnExit.setBorder(null);
		btnExit.setContentAreaFilled(false);
		btnExit.setIcon(new ImageIcon(exitIcon));
		btnExit.setRolloverIcon(new ImageIcon(exitIconHover));
		
		add(btnExit, "cell 1 0, alignx right");
		
	}
	
	public JButton getbtnExit() {
		return btnExit;
	}
}
