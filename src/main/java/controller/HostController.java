package controller;

import java.awt.event.ActionEvent;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JOptionPane;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import model.Host;
import model.Supply;
import view.HostDialog;
import view.InventoryForm;

public class HostController {

	private List<String> hosts;
	private HostDialog dlgHost;
	private Host host;
	
	
	
	public HostController(HostDialog dlgHost) {
		
		this.dlgHost = dlgHost;
		host=new Host();
		
		populate();
		
		
		this.dlgHost.getBtnSelect().addActionListener((ActionEvent e)->{
			
			openInventoryForm();
		});
	
				
	}
	private void openInventoryForm() {
		
		host.setHost(dlgHost.getCbxHost().getSelectedItem().toString());
		Supply supply=new Supply();
		 InventoryForm frmInventory=new InventoryForm();
	
		InventoryControl inventoryController=new InventoryControl(host,supply,frmInventory);
		 frmInventory.setVisible(true);
		 dlgHost.dispose();
		
	}
	
	private void populate() {
		hosts=getHost();
		
		for(String host:hosts) {
			dlgHost.getCbxMHost().addElement(host);
		}
		
		dlgHost.getCbxHost().setModel(dlgHost.getCbxMHost());
		
		
		
	}
	
	@SuppressWarnings("unchecked")
	private List<String> getHost() {
		
		hosts=new ArrayList<>();
		
		
		try {
		String source=getFolderPath("hosts")+"\\hosts.json";
		try (FileReader reader = new FileReader(source)) {
			JsonElement fileElement=JsonParser.parseReader(reader);
			JsonObject fileObject=fileElement.getAsJsonObject();
			
			JsonArray hostArray=fileObject.get("host").getAsJsonArray();
			
			Gson g=new Gson();
			hosts=g.fromJson(hostArray,ArrayList.class);
		} catch (JsonIOException | JsonSyntaxException e) {
			
			JOptionPane.showMessageDialog(null, e,"JSONIO/JsonSyntax Error", JOptionPane.ERROR_MESSAGE);
		}
		
		
		}catch(IOException e) {
			JOptionPane.showMessageDialog(null, e,"IO Error", JOptionPane.ERROR_MESSAGE);
		} catch (URISyntaxException e1) {
			JOptionPane.showMessageDialog(null, e1,"URI Error", JOptionPane.ERROR_MESSAGE);
		}
		
		
		return hosts;
	}
	
	 private Path getFolderPath(String folderName) throws URISyntaxException, IOException {
		 	
	 		
	 		
		    URI uri = getClass().getClassLoader().getResource(folderName).toURI();
		    FileSystem fileSystem=null;
		    if ("jar".equals(uri.getScheme())) {
		    	try {
		    	 fileSystem = FileSystems.newFileSystem(uri, Collections.emptyMap(), null);
		         
		    	 
		    }catch (FileSystemAlreadyExistsException e) {
		    	
		    }
		    finally {
		    		if(fileSystem!=null) {
		    			fileSystem.close();
		    		}
		    }
		    	return fileSystem.getPath(folderName);		
		    }
		    else {
		      return Paths.get(uri);
		    }
			
		    
		  }
	
	
}
