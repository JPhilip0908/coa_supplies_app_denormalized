package controller;

import connection.DBConnection;
import dao.UnitDao;
import dao.impl.UnitDaoImpl;
import model.Unit;
import view.dialogs.UnitDialog;

public class UnitDialogController {
	private final UnitDialog unitDialog;
	private final DBConnection connection;
	
	
	public UnitDialogController(UnitDialog unitDialog, DBConnection connection) {
		this.unitDialog=unitDialog;
		this.connection=connection;
		
		this.unitDialog.getBtnSave().addActionListener(event->saveUnit());
		
		this.unitDialog.getHeader().getbtnExit().addActionListener(event->unitDialog.dispose());
	}
	
	
	private void saveUnit() {
		UnitDao unitDao=new UnitDaoImpl(connection);
		Unit unit=new Unit();
		unit.setUnit(String.valueOf(unitDialog.getTxtUnit().getText()));
		unitDao.save(unit);
	}
	
}
