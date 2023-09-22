package dao.impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import connection.DBConnection;
import dao.UnitDao;
import lombok.RequiredArgsConstructor;
import model.Unit;
import query.SupplyQuery;
import query.UnitQuery;

@RequiredArgsConstructor
public class UnitDaoImpl implements UnitDao {

	private final DBConnection connection;
	
	@Override
	public List<Unit> findAll() {
		connection.connect();
		List<Unit> units=new ArrayList<>();
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(UnitQuery.FIND_UNITS)){
			ResultSet result=preparedStatement.executeQuery();
				while(result.next()) {
					units.add(new Unit(result.getInt("unit_id"),result.getString("unit")));
				}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return units;
	}

	@Override
	public Unit findById(int id) {
		connection.connect();
		Unit unit=new Unit();
		try(PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(UnitQuery.FIND_UNIT)){
			preparedStatement.setInt(1, id);
			ResultSet result=preparedStatement.executeQuery();
			
			if(result.next()) {
				unit.setUnit(result.getString("unit"));
			}else {
				JOptionPane.showMessageDialog(null, "Unit with this id(" + id +") not found", "Not Found",JOptionPane.ERROR_MESSAGE);
			}
			
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return unit;
	}

	@Override
	public void save(Unit unit) {
		connection.connect();
		try(PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(UnitQuery.CREATE_UNIT,PreparedStatement.RETURN_GENERATED_KEYS)){
			preparedStatement.setString(1,unit.getUnit());

			int affectedRows=preparedStatement.executeUpdate();

			if(affectedRows>0) {
				ResultSet generatedKeys=preparedStatement.getGeneratedKeys();

				if(generatedKeys.next()) {
					int unitId=generatedKeys.getInt(1);
					JOptionPane.showMessageDialog(null,"Unit ID " + unitId + " has been created.","Success",JOptionPane.INFORMATION_MESSAGE);
				}

			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding creating new unit.","Error",JOptionPane.ERROR_MESSAGE);
			}

		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}

	}

	@Override
	public void update(Unit unit) {
		connection.connect();
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(UnitQuery.UPDATE_UNIT)){
			preparedStatement.setString(1, unit.getUnit());
			preparedStatement.setInt(2, unit.getUnitId());
			
			
			int affectedRows=preparedStatement.executeUpdate();
			
			if(affectedRows>0) {
				JOptionPane.showMessageDialog(null, "Unit ID: " + unit.getUnitId() + " has been updated.","Success",JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding updating the unit.","Error",JOptionPane.ERROR_MESSAGE);
			}
			
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}

	@Override
	public void delete(int id) {
		connection.connect();
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(UnitQuery.DELETE_UNIT)){
			preparedStatement.setInt(1, id);
			int affectedRows=preparedStatement.executeUpdate();
			
			if(affectedRows>0) {
				JOptionPane.showMessageDialog(null, "Unit ID: " + id + " has been deleted.","Success",JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding deleting an existing unit.","Error",JOptionPane.ERROR_MESSAGE);
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}

	@Override
	public int findId(String unit) {
		connection.connect();
		try(PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(UnitQuery.FIND_UNIT_ID)){
			preparedStatement.setString(1, unit);
			ResultSet result=preparedStatement.executeQuery();
			
			if(result.next()) {
				return result.getInt("unit_id");
			}else {
				JOptionPane.showMessageDialog(null, unit + " does not exists to the database", "Error",JOptionPane.ERROR_MESSAGE);
			}
			
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return -1;
	}

	@Override
	public int getLastRowId() {
		connection.connect();
		int lastId=0;
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(UnitQuery.GET_LAST_ROW_ID)){
			ResultSet result=preparedStatement.executeQuery();
			if(result.next()) {
				lastId = result.getInt("unit_id");
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return lastId;
	}

}
