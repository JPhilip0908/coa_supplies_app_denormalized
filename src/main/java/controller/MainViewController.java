package controller;

import java.util.List;

import connection.DBConnection;
import dao.SupplyDao;
import dao.impl.SupplyDaoImpl;
import dto.SupplyDTO;
import view.MainView;

public class MainViewController {

	private MainView mainView;
	
	private DBConnection connection;
	
	public MainViewController(MainView mainView, DBConnection connection) {
		this.mainView=mainView;
		this.connection=connection;
		
		viewSupplies();
	}
	
	public void viewSupplies() {
		SupplyDao supplyDao=new SupplyDaoImpl(connection);
		mainView.getTableModel().setRowCount(0);
		
		List<SupplyDTO> supplies=supplyDao.findAll();
		
		supplies.forEach(supply->{
			mainView.getTableModel().addRow(new Object[] {
					supply.getSupplyId(),
					supply.getName(),
					supply.getDescription(),
					supply.getUnit(),
					supply.getQuantity(),
					supply.getConsumed()
			});
			
		});
	}
	
}
