package dao.impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import connection.DBConnection;
import dao.SupplyDao;
import dto.SupplyDTO;
import model.Supply;
import model.Unit;
import query.SupplyQuery;
import utils.SupplyConverter;

public class SupplyDaoImpl implements SupplyDao {
	
	private DBConnection connection;
	private ResultSet result;
	
	public SupplyDaoImpl(DBConnection connection) {
		this.connection=connection;
	}

	@Override
	public List<SupplyDTO> findAll() {
		connection.connect();
		List<SupplyDTO> supplies=new ArrayList<>();
		Supply supply = new Supply();
		Unit unit =new Unit();
		
		try (PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(SupplyQuery.VIEW_SUPPLIES);){
			result=preparedStatement.executeQuery();
			
			while(result.next()) {
				supply.setSupplyId(result.getInt("supply_id"));
				supply.setName(result.getString("name"));
				supply.setDescription(result.getString("description"));
				unit.setUnit(result.getString("unit"));				
				supply.setQuantity(result.getInt("quantity"));
				supplies.add(SupplyConverter.toDTO(supply, unit, result.getInt("consumed")));
				connection.getSQLConnection().close();
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return supplies;
	}

	@Override
	public Supply findById(int id) {
		Supply supply=new Supply();
		try(PreparedStatement preparedStatement = connection.getSQLConnection().prepareStatement(SupplyQuery.SEARCH_SUPPLIES_BY_ID);){
			preparedStatement.setInt(1, id);
			result=preparedStatement.executeQuery();
			
			if(result.next()) {
				
				supply.setSupplyId(id);
				supply.setName(result.getString("name"));
				supply.setDescription(null);
				supply.setUnit(result.getInt("unit"));
				supply.setQuantity(result.getInt("quantity"));
				
				return supply;
				
			}else {
				JOptionPane.showMessageDialog(null, "Supply with this id(" + id +") not found", "Error",JOptionPane.ERROR_MESSAGE);
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		return null;
	}

	@Override
	public void save(Supply supply) {
		connection.connect();
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(SupplyQuery.CREATE_SUPPLY,PreparedStatement.RETURN_GENERATED_KEYS)){
			preparedStatement.setString(1, supply.getName());
			preparedStatement.setString(2, supply.getDescription());
			preparedStatement.setInt(3, supply.getUnit());
			preparedStatement.setInt(4, supply.getQuantity());
			
			int affectedRows=preparedStatement.executeUpdate();
			
			if(affectedRows>0) {
				ResultSet generatedKeys=preparedStatement.getGeneratedKeys();
				
				if(generatedKeys.next()) {
					int supplyId=generatedKeys.getInt(1);
					JOptionPane.showMessageDialog(null,"Supply ID: " + supplyId + " has been created.","Success",JOptionPane.INFORMATION_MESSAGE);
				}
				
				
			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding creating new supply.","Error",JOptionPane.ERROR_MESSAGE);
			}
			
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}

	@Override
	public void update(Supply supply) {
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(SupplyQuery.UPDATE_SUPPLY)){
			preparedStatement.setString(1, supply.getName());
			preparedStatement.setString(2, supply.getDescription());
			preparedStatement.setInt(3, supply.getUnit());
			preparedStatement.setInt(4, supply.getQuantity());
			preparedStatement.setInt(5, supply.getSupplyId());
			
			int affectedRows=preparedStatement.executeUpdate();
			
			if(affectedRows>0) {
				JOptionPane.showMessageDialog(null, "Supply ID: " + supply.getSupplyId() + " has been updated.","Success",JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding updating the supply.","Error",JOptionPane.ERROR_MESSAGE);
			}
			
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
	}

	@Override
	public void delete(int id) {
		try(PreparedStatement preparedStatement=connection.getSQLConnection().prepareStatement(SupplyQuery.DELETE_SUPPLY)){
			preparedStatement.setInt(1, id);
			int affectedRows=preparedStatement.executeUpdate();
			
			if(affectedRows>0) {
				JOptionPane.showMessageDialog(null, "Supply ID: " + id + " has been deleted.","Success",JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(null,"There might be an issue regarding deleting an existing supply.","Error",JOptionPane.ERROR_MESSAGE);
			}
		}catch(SQLException ex) {
			JOptionPane.showMessageDialog(null, ex,"Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}

}
