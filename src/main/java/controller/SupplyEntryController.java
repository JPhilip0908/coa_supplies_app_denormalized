package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import connection.DBConnection;
import dao.SupplyDao;
import dao.UnitDao;
import dao.impl.SupplyDaoImpl;
import dao.impl.UnitDaoImpl;
import model.Supply;
import model.Unit;
import view.dialogs.SupplyEntryDialog;

public class SupplyEntryController {

	private final SupplyEntryDialog supplyEntryDialog;
	private final DBConnection connection;
	public SupplyEntryController(SupplyEntryDialog supplyEntryDialog, DBConnection connection) {
		this.supplyEntryDialog=supplyEntryDialog;
		this.connection=connection;
		
		viewUnits();
		
		supplyEntryDialog.getBtnSave().addActionListener(event->saveSupply());
		
		supplyEntryDialog.getHeader().getbtnExit().addActionListener(event->supplyEntryDialog.dispose());
	}
	
	public void viewUnits() {
		UnitDao unitDao = new UnitDaoImpl(connection);
		List<Unit> units=new ArrayList<>();
		units=unitDao.findAll();
		supplyEntryDialog.getCbxMUnit().addElement("");
		units.forEach(unit-> supplyEntryDialog.getCbxMUnit().addElement(unit.getUnit()));
		supplyEntryDialog.getCbxUnit().setModel(supplyEntryDialog.getCbxMUnit());
	}
	
	private void saveSupply() {
		SupplyDao supplyDao=new SupplyDaoImpl(connection);
		Supply supply=new Supply();
		
		supply.setName(supplyEntryDialog.getTxtName().getText());
		supply.setDescription(supplyEntryDialog.getTxtDescription().getText());
		
		int unitId=new UnitDaoImpl(connection).findId(String.valueOf(supplyEntryDialog.getCbxUnit().getSelectedItem()));
		supply.setUnit(unitId);
		
		supplyDao.save(supply);
	}
	
	
}
