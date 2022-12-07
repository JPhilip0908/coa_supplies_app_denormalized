package view.dialogs;

import javax.swing.*;

import model.interfaces.GUIMethod;
import view.InventoryForm;

import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;

public class BackupRestoreDialog extends JDialog implements GUIMethod {
	
	private JPanel panel;
	private JLabel lblProcess;
	
	private InventoryForm frmInventory;
	public BackupRestoreDialog(InventoryForm frmInventory) {
		this.frmInventory=frmInventory;
		init();
		initComponents();
	}

	@Override
	public void init() {
		setModal(true);
		setUndecorated(true);
		setSize(260,45);
		setLocationRelativeTo(null);
		
	}

	@Override
	public void initComponents() {
		
		panel=new JPanel();
		getContentPane().add(panel);
		panel.setLayout(new CardLayout(0, 0));
		
		lblProcess=new JLabel();
		lblProcess.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblProcess.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblProcess);
		
	}

	public JLabel getLblProcess() {
		return lblProcess;
	}

	
	
	
}
