package controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import connection.DBConnection;
import dao.SupplyDao;
import dao.UnitDao;
import dao.impl.SupplyDaoImpl;
import dao.impl.UnitDaoImpl;
import dto.SupplyDTO;
import model.Supply;
import model.Unit;
import utils.SupplyConverter;
import view.MainView;
import view.dialogs.SupplyControlDialog;
import view.dialogs.SupplyEntryDialog;
import view.dialogs.UnitDialog;


public class MainViewController {

	private final MainView mainView;
	private final DBConnection connection;
	
	public MainViewController(MainView mainView, DBConnection connection) {
		this.mainView=mainView;
		this.connection=connection;
		this.connection.connect();
		
		
		this.mainView.getBtnPrint().addMouseListener(new PopPrintListener());
		
		this.mainView.getBtnBackup().addMouseListener(new BackupListener());
		
		this.mainView.getBtnSuppliesControl().addMouseListener(new PopStockListener());
		
		this.mainView.getBtnNewSupply().addActionListener(event->showSupplyEntryDialog(mainView.getBtnNewSupply().getActionCommand()));
		
		this.mainView.getBtnNewSupply().addActionListener(event->showSupplyEntryDialog(mainView.getBtnUpdate().getActionCommand()));
		
		this.mainView.getTablePanel().getTable().addMouseListener(new TablePanelListener());
		
		this.mainView.getBtnSuppliesControl().addActionListener(event->showSuppliesControlDialog());
		
		viewSupplies();
		
		initializeSettingMenu();
		
	}
	
	private void showSuppliesControlDialog() {
		SupplyControlDialog supplyControlDialog=new SupplyControlDialog(mainView);
		SupplyControlDialogController supplyControlDialogController=new SupplyControlDialogController(supplyControlDialog,connection);
		supplyControlDialog.setVisible(true);
	}
	private void viewSupplies() {
		SupplyDao supplyDao=new SupplyDaoImpl(connection);
		mainView.getTableModel().setRowCount(0);
		
		List<SupplyDTO> supplies=supplyDao.findAll();
		
		supplies.forEach(supply->
			mainView.getTableModel().addRow(new Object[] {
					supply.getSupplyId(),
					supply.getName(),
					supply.getDescription(),
					supply.getUnit(),
					supply.getQuantity(),
					supply.getConsumed()
			})
		);
	}
	


	private void showSupplyEntryDialog(String action) {
		SupplyEntryDialog supplyEntryDialog=new SupplyEntryDialog(mainView);
		SupplyEntryController supplyEntryController=new SupplyEntryController(supplyEntryDialog,connection);
		
		if(action.equals("Create")) {
			supplyEntryDialog.getTxtQuantity().setEnabled(false);
			
			supplyEntryDialog.getTxtQuantity().setText("To be filled when adding supplies");
		
			SupplyDao supplyDao=new SupplyDaoImpl(connection);
			supplyEntryDialog.getTxtID().setText(String.valueOf(supplyDao.getLastRowId()+1));
			supplyEntryDialog.setVisible(true);
			
		}else {
			SupplyDTO supplyDTO=new SupplyDTO();
			supplyEntryDialog.getTxtID().setText(String.valueOf(supplyDTO.getSupplyId()));
			supplyEntryDialog.getTxtName().setText(String.valueOf(supplyDTO.getName()));
			supplyEntryDialog.getTxtDescription().setText(String.valueOf(supplyDTO.getDescription()));
			supplyEntryDialog.getCbxMUnit().setSelectedItem(String.valueOf(supplyDTO.getUnit()));
			supplyEntryDialog.getTxtQuantity().setText(String.valueOf(supplyDTO.getQuantity()));
		}
		
		
	}
	
	
	
	private SupplyDTO getSupplyFromTable() {
		int selectedRow=mainView.getTablePanel().getTable().convertRowIndexToModel(mainView.getTablePanel().getTable().getSelectedRow());
		int idFromSelectedRow=Integer.parseInt(String.valueOf(mainView.getTablePanel().getTable().getValueAt(selectedRow,0)));
		
		SupplyDao supplyDao=new SupplyDaoImpl(connection);
		Supply supply =supplyDao.findById(idFromSelectedRow);
		
		UnitDao unitDao=new UnitDaoImpl(connection);
		Unit unit=unitDao.findById(supply.getUnit());
		
		return SupplyConverter.toDTO(supply, unit);
	}
	
	private void initializeSettingMenu() {
		mainView.getAddUnit().addActionListener(event->showUnitDialog());
	}
	
	private void showUnitDialog() {
		UnitDialog unitDialog=new UnitDialog(mainView);
		UnitDialogController unitController=new UnitDialogController(unitDialog,connection);
		
		UnitDao unitDao=new UnitDaoImpl(connection);
		unitDialog.getTxtID().setText(String.valueOf(unitDao.getLastRowId()+1));
		unitDialog.setVisible(true);
		
	}
	
	private class TablePanelListener extends MouseAdapter{
		@Override
		public void mouseClicked(MouseEvent e) {
			try {
				if(e.getClickCount()==1) {
					getSupplyFromTable();

				}

			}catch(Exception ex) {}
		}

		@Override
		public void mousePressed(MouseEvent e) {
			mainView.getBtnDelete().setEnabled(true);
			mainView.getBtnUpdate().setEnabled(true);

		}
	}
	private class BackupListener extends MouseAdapter{
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==1){
				mainView.getPopSetting().show(e.getComponent(), e.getX(), e.getY());
			}
		}
	}
	private class PopPrintListener extends MouseAdapter{
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==1){
				mainView.getPopPrint().show(e.getComponent(), e.getX(), e.getY());
			}
		}
	}
	private class PopStockListener extends MouseAdapter{
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==1) {
				mainView.getPopStock().show(e.getComponent(),e.getX(),e.getY());
			}
		}
	}

}
