package controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.ProcessBuilder.Redirect;
import java.net.URL;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileFilter;

import iorenderer.StreamRender;
import model.Item;
import model.QuarterlyReport;
import model.Supply;
import model.Transaction;
import model.connection.DBConnection;
import model.interfaces.SQLStatements;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRPropertiesUtil;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
import view.InventoryForm;
import view.dialogs.BackupRestoreDialog;
import view.dialogs.InventoryInputDialog;
import view.dialogs.TransactionDialog;


public class InventoryControl implements SQLStatements{
	
	private Supply supply;
	private InventoryForm frmInventory;
	private DBConnection connect;
	private Connection sqlConn;
	private PreparedStatement pst;
	private ResultSet rs;
	private List<Transaction> transactions;
	private List<Supply> supplies;
	
	@SuppressWarnings("rawtypes")
	private List<QuarterlyReport> quarterlyReports;
	private InventoryInputDialog dlgInventoryInput;
	private InputControl inputController;
	private String action;
	private JFileChooser fileChooser;
	private File file;
	private String path,zipPath,savePath;
	private BackupRestoreDialog dlgBackupRestore;
	private Thread thread;
	
	public InventoryControl(Supply supply, InventoryForm frmInventory) {
		connect=new DBConnection();
		connect.connectDB();
		
		sqlConn=connect.getSQLConn();
		
		
		this.supply=supply;
		this.frmInventory=frmInventory;
		this.dlgBackupRestore =new BackupRestoreDialog(frmInventory);
		
		
		
			displayTable();
		
		
		frmInventory.getBtnNewItem().addActionListener((ActionEvent e)->{
			
			dlgInventoryInput=new InventoryInputDialog(frmInventory);
			inputController=new InputControl(supply,dlgInventoryInput);
			populate();
			dlgInventoryInput.getTxtAdded().setEnabled(false);
			dlgInventoryInput.getTxtConsumed().setEnabled(false);
			dlgInventoryInput.getTxtRemaining().setEnabled(false);
			
			//change label of txtRemaining to "Quantity"
			dlgInventoryInput.getTxtRemaining().setBorder(new TitledBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(128, 0, 0)), "Quantity", 
					TitledBorder.LEADING, TitledBorder.TOP, new Font("Verdana",Font.PLAIN,12), new Color(0, 80, 181)));	
			
			dlgInventoryInput.getTxtRemaining().setText("To be filled when adding supplies");
			dlgInventoryInput.setAction("New");
			inputController.loadID();
			dlgInventoryInput.setVisible(true);
			
			
		});
		
		//command for x button
		frmInventory.getHeader().getbtnExit().addActionListener((ActionEvent e)->{frmInventory.dispose();});
		
		
		//show popupmenu
		frmInventory.getBtnPrint().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==1){
		            frmInventory.getPopUp().show(e.getComponent(), e.getX(), e.getY());
		            }
			}
		});
		
		frmInventory.getBtnBackup().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==1){
		            frmInventory.getPopBackup().show(e.getComponent(), e.getX(), e.getY());
		            }
			}
		});
		frmInventory.getBtnDelete().addActionListener((ActionEvent e)->{deleteItem();});
		
		frmInventory.getBtnUpdate().addActionListener((ActionEvent e)->{
			
			dlgInventoryInput=new InventoryInputDialog(frmInventory);
			inputController=new InputControl(supply,dlgInventoryInput);
			populate();
			dlgInventoryInput.getTxtID().setText(String.valueOf(supply.getItemNo()));
			dlgInventoryInput.getTxtItem().setText(supply.getItemName());
			dlgInventoryInput.getCbxUnit().getModel().setSelectedItem(supply.getUnit());
			dlgInventoryInput.getTxtAdded().setText(String.valueOf(supply.getQuantityAdded()));
			dlgInventoryInput.getTxtConsumed().setText(String.valueOf(supply.getQuantityConsumed()));
			dlgInventoryInput.getTxtRemaining().setText(String.valueOf(supply.getRemainingQuantity()));
			dlgInventoryInput.setAction("Update");
			dlgInventoryInput.setVisible(true);
			
			
			
		});
		
		frmInventory.getBtnAdd().addActionListener((ActionEvent e)->{
			
			action="Add";
			TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
			TransactionControl transControl=new TransactionControl(supply,dlgTransaction,action);		
			System.out.println(action);
			dlgTransaction.setVisible(true);
			
			
			
		});
		
		frmInventory.getBtnRequest().addActionListener((ActionEvent e)->{
			action="Consume";
			TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
			TransactionControl transControl=new TransactionControl(supply,dlgTransaction,action);	
			System.out.println(action);
			dlgTransaction.setVisible(true);
			
		});
		
		frmInventory.getTablePanel().getTable().addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					if(e.getClickCount()==1) {
						getTableData();
						
					}
					
				}catch(Exception ex) {}
			}
			
			@Override
			public void mousePressed(MouseEvent e) {
				frmInventory.getBtnDelete().setEnabled(true);
				frmInventory.getBtnUpdate().setEnabled(true);
				
			}
		});
		
	
		frmInventory.getPrintLog().addActionListener((ActionEvent e)->{
			printInventoryLog();
			
			
		});
		
		frmInventory.getPrintReport().addActionListener((ActionEvent e)->{
			printInventoryReports();
		});
		
		frmInventory.getBackup().addActionListener((ActionEvent e)->{
			fileChooser=new JFileChooser();
			
			file=new File("");
			fileChooser.setSelectedFile(new File(toNameFile("")));
			int click =fileChooser.showSaveDialog(frmInventory);
			
			if(click==JFileChooser.APPROVE_OPTION) {
				file=fileChooser.getSelectedFile();
				savePath=file.getParent();
				savePath=toNameFile(savePath);
				
				
				dlgBackupRestore.getLblProcess().setText("Backing up.......");
				dlgBackupRestore.setVisible(true);
			}
			
		});
		
		frmInventory.getRestore().addActionListener((ActionEvent e)->{
			try {
			fileChooser=new JFileChooser();
			fileChooser.setFileFilter(new FileFilter() {

				@Override
				public boolean accept(File file) {
					String name=file.getName();
					return file.isDirectory() || name.endsWith(".zip");
				}
			
				@Override
				public String getDescription() {
					return "File SQL";
				}
							
							
			});
			
			int click=fileChooser.showOpenDialog(frmInventory);
			file=fileChooser.getSelectedFile();
			
			if(click==JFileChooser.APPROVE_OPTION) {
				
				path=file.getCanonicalPath();
				
				if(JOptionPane.showConfirmDialog(frmInventory, "Are you sure to restore?", 
				"Restore",JOptionPane.YES_NO_OPTION ,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION) {
					
					dlgBackupRestore.getLblProcess().setText("Restoring.......");
					dlgBackupRestore.setVisible(true);
					
				}
				
			}
				
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
		
		dlgBackupRestore.addWindowListener(new WindowAdapter() {
			
			public void windowClosing(WindowEvent e) {
				//dlgBackupRestore.dispose();
			}
			
			public void windowOpened(WindowEvent e) {
				if (dlgBackupRestore.getLblProcess().getText().equals("Backing up.......")) {
					BackupDatabase(dlgBackupRestore,savePath);
				}else if(dlgBackupRestore.getLblProcess().getText().equals("Restoring.......")) {
					restoreDatabase(dlgBackupRestore,path);
				}
			}
			
		});
	}
	
	//display data to table
	private void displayTable() {
		try {
			pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
			
			rs=pst.executeQuery();
			frmInventory.getTableModel().setRowCount(0);
			while(rs.next()) {
				frmInventory.getTableModel().addRow(new Object[] {
						rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_added"),rs.getInt("qty_consumed"),rs.getInt("qty_remaining")});
				
				
			}
		}catch(SQLException | NullPointerException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);	
		}
	}
	
	//get selected data from table
	private void getTableData() {
		int row=frmInventory.getTablePanel().getTable().getSelectedRow();
		
		try {
			supply.setItemNo(Integer.parseInt(frmInventory.getTableModel().getValueAt(row, 0).toString()));
			pst=sqlConn.prepareStatement(SEARCH_ITEM);
			pst.setInt(1, supply.getItemNo());
			rs=pst.executeQuery();
			
			if(rs.next()) {
				supply.setItemNo(rs.getInt("item_id"));
				supply.setItemName(rs.getString("item"));
				supply.setUnit(rs.getString("unit"));
				supply.setQuantityAdded(rs.getInt("qty_added"));
				supply.setQuantityConsumed(rs.getInt("qty_consumed"));
				supply.setRemainingQuantity(rs.getInt("qty_remaining"));
				
			}
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	//populate combobox from input dialog
	private void populate() {
		try {
			pst=sqlConn.prepareStatement(CON_TBLUNIT);
			rs=pst.executeQuery();
			dlgInventoryInput.getCbxMUnit().addElement("");
			while(rs.next()) {
				dlgInventoryInput.getCbxMUnit().addElement(rs.getString("unit"));
			}
			dlgInventoryInput.getCbxUnit().setModel(dlgInventoryInput.getCbxMUnit());
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"", JOptionPane.ERROR_MESSAGE);
		}
	}
	private void deleteItem() {
		int reply=JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this item?","Are you sure?",JOptionPane.YES_NO_OPTION);
		
		if(reply==JOptionPane.YES_OPTION) {
			try {
				pst=sqlConn.prepareStatement(DELETE_ITEM);
				pst.setInt(1,supply.getItemNo());
				
				int i=pst.executeUpdate();
				if(i==1) {
					JOptionPane.showMessageDialog(null, "Item " + supply.getItemName() + " has been deleted!","Deleted",JOptionPane.INFORMATION_MESSAGE);
					refreshTableData();
				}
				
			}
			catch(SQLException e) {
				JOptionPane.showMessageDialog(null, e,"", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	
	private void refreshTableData() {
		
		try {
			pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
			rs=pst.executeQuery();
			frmInventory.getTableModel().setRowCount(0);
			while(rs.next()) {
				frmInventory.getTableModel().addRow(new Object[] {
						rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_added"),rs.getInt("qty_consumed"),rs.getInt("qty_remaining")});
				
				
			}
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void printInventoryLog() {
		

		try {
		LocalDate year=LocalDate.now();
		transactions=new ArrayList<>();
		String date="";	
		String[] options= {"","All","January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		JComboBox<String> option=new JComboBox<>(options);
		JOptionPane.showMessageDialog(null,option,"Select Month",JOptionPane.QUESTION_MESSAGE);
		
			
		
		if (option.getSelectedItem().equals("All")) {
			pst=sqlConn.prepareStatement(CON_TBLTRANSACTIONNOW);
			pst.setInt(1, year.getYear());
			
			rs=pst.executeQuery();
			
			while(rs.next()) {
				date=rs.getInt("month") + "/" + rs.getInt("day") + "/" +rs.getInt("year");
				transactions.add(new Transaction(rs.getInt("trans_id"),rs.getInt("item_id"),rs.getString("item") ,rs.getString("unit"),rs.getString("action"),
						rs.getInt("quantity"),date,rs.getString("entity")));
			
			}
			generateInventoryLog(transactions);
		}
		else if(option.getSelectedIndex()==0) {}
		
		else{
			pst=sqlConn.prepareStatement(SEARCH_TRANSACTIONMONTH);
			pst.setInt(1, option.getSelectedIndex()-1);
			System.out.println(option.getSelectedIndex());
			rs=pst.executeQuery();
			while(rs.next()) {
			date=rs.getInt("month") + "/" + rs.getInt("day") + "/" +rs.getInt("year");
			transactions.add(new Transaction(rs.getInt("trans_id"),rs.getInt("item_id"),rs.getString("item") ,rs.getString("unit"),rs.getString("action"),
					rs.getInt("quantity"),date,rs.getString("entity")));
			
			}
			generateInventoryLog(transactions);
		}
			
		} catch (SQLException|FileNotFoundException |JRException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	private void generateInventoryLog(List<Transaction> transactions) throws FileNotFoundException, JRException {
		
		DefaultJasperReportsContext context = DefaultJasperReportsContext.getInstance();
		JRPropertiesUtil.getInstance(context).setProperty("net.sf.jasperreports.xpath.executer.factory",
		    "net.sf.jasperreports.engine.util.xml.JaxenXPathExecuterFactory");
		
		JRBeanCollectionDataSource itms=new JRBeanCollectionDataSource(transactions);
		
		Map<String,Object> parameters=new HashMap<>();
		parameters.put("InvLogsBean", itms);
		
	
			InputStream input=new FileInputStream(new File("").getAbsolutePath()+"\\src\\main\\resources\\reports\\InventoryLogs.jrxml");
			
			JasperDesign jDesign=JRXmlLoader.load(input);
			
			JasperReport jReport=JasperCompileManager.compileReport(jDesign);
			
			JasperPrint jPrint=JasperFillManager.fillReport(jReport, parameters,new JREmptyDataSource());
			
			JasperViewer.viewReport(jPrint,false);
	}
	

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void printInventoryReports() {
		
//		int firstQtrAdded=0;
//		int secondQtrAdded=0;
//		int thirdQtrAdded=0;
//		int fourthQtrAdded=0;
//		int firstQtrConsumed=0;
//		int secondQtrConsumed=0;
//		int thirdQtrConsumed=0;
//		int fourthQtrConsumed=0;
		
		String firstQtrAdded="";
		String secondQtrAdded="";
		String thirdQtrAdded="";
		String fourthQtrAdded="";
		String firstQtrConsumed="";
		String secondQtrConsumed="";
		String thirdQtrConsumed="";
		String fourthQtrConsumed="";
		AtomicInteger i=new AtomicInteger(0);
		
		supplies=getSupplies();
		quarterlyReports=new ArrayList<>();
		transactions=getTransactions();
		
		for(int in=0;in<supplies.size();in++)	{
			
				
			firstQtrAdded=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()<=3 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Add"))
					.mapToInt(n->n.getQuantity()).sum());
			
			secondQtrAdded=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>3 && transaction.getMonth()<=6 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Add"))
					.mapToInt(n->n.getQuantity()).sum());
			
			thirdQtrAdded=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>6 && transaction.getMonth()<=9 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Add"))
					.mapToInt(n->n.getQuantity()).sum());
			
			fourthQtrAdded=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>9 && transaction.getMonth()<=12 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Add"))
					.mapToInt(n->n.getQuantity()).sum());
			
			firstQtrConsumed=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()<=3 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Consume"))
					.mapToInt(n->n.getQuantity()).sum());
			
			secondQtrConsumed=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>3 && transaction.getMonth()<=6 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Consume"))
					.mapToInt(n->n.getQuantity()).sum());
			
			thirdQtrConsumed=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>6 && transaction.getMonth()<=9 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Consume"))
					.mapToInt(n->n.getQuantity()).sum());
			
			fourthQtrConsumed=String.valueOf(transactions.stream().filter((transaction)->transaction.getMonth()>9 && transaction.getMonth()<=12 & transaction.getItemNo()==supplies.get(Integer.parseInt(i.toString())).getItemNo() & transaction.getAction().equals("Consume"))
					.mapToInt(n->n.getQuantity()).sum());
			
			i.getAndAdd(1);
			
//			quarterlyReports.add(new QuarterlyReport(
//					supplies.get(in).getItemNo(),
//					supplies.get(in).getItemName(),
//					supplies.get(in).getUnit(),
//					firstQtrAdded,
//					secondQtrAdded,
//					thirdQtrAdded,
//					fourthQtrAdded,
//					firstQtrConsumed,
//					secondQtrConsumed,
//					thirdQtrConsumed,
//					fourthQtrConsumed,
//					supplies.get(in).getRemainingQuantity()));
			
			quarterlyReports.add(new QuarterlyReport(
					supplies.get(in).getItemNo(),
					supplies.get(in).getItemName(),
					supplies.get(in).getUnit(),
					(firstQtrAdded.equals("0")?"":firstQtrAdded),
					(secondQtrAdded.equals("0")?"":secondQtrAdded),
					(thirdQtrAdded.equals("0")?"":thirdQtrAdded),
					(fourthQtrAdded.equals("0")?"":fourthQtrAdded),
					(firstQtrConsumed.equals("0")?"":firstQtrConsumed),
					(secondQtrConsumed.equals("0")?"":secondQtrConsumed),
					(thirdQtrConsumed.equals("0")?"":thirdQtrConsumed),
					(fourthQtrConsumed.equals("0")?"":fourthQtrConsumed),
					supplies.get(in).getRemainingQuantity()));
			
			
		}
		
		
		try {
			generateInventoryReport(quarterlyReports);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JRException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@SuppressWarnings("rawtypes")
	private void generateInventoryReport(List<QuarterlyReport> quarterlyReports) throws FileNotFoundException, JRException{
		DefaultJasperReportsContext context = DefaultJasperReportsContext.getInstance();
		JRPropertiesUtil.getInstance(context).setProperty("net.sf.jasperreports.xpath.executer.factory",
		    "net.sf.jasperreports.engine.util.xml.JaxenXPathExecuterFactory");
		
		JRBeanCollectionDataSource itms=new JRBeanCollectionDataSource(quarterlyReports);
		
		Map<String,Object> parameters=new HashMap<>();
		parameters.put("ReportBean", itms);
	//	parameters.put("date",date.getMonth() + " " + date.getYear());
		
	
			InputStream input=new FileInputStream(new File("").getAbsolutePath()+"\\src\\main\\resources\\reports\\InventoryReports.jrxml");
			
			JasperDesign jDesign=JRXmlLoader.load(input);
			
			JasperReport jReport=JasperCompileManager.compileReport(jDesign);
			
			JasperPrint jPrint=JasperFillManager.fillReport(jReport, parameters,new JREmptyDataSource());
			
			JasperViewer.viewReport(jPrint,false);
	}
	
	
	public List<Transaction> getTransactions(){
		
		transactions=new ArrayList<>();
		try {
		
		LocalDate date=LocalDate.now();
		pst=sqlConn.prepareStatement(CON_TBLTRANSACTIONNOW);
		pst.setInt(1, date.getYear());
		rs=pst.executeQuery();
				
			while (rs.next()) {
				transactions.add(new Transaction(rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getString("action"),rs.getInt("quantity"),rs.getInt("month"),rs.getInt("year")));
				
				}
			
			}catch(SQLException e) {
				e.printStackTrace();
			}
		return transactions;
			
	}
	
	public List<Supply> getSupplies(){
		supplies=new ArrayList<>();
		try {
			
			pst=sqlConn.prepareStatement(CON_TBLSUPPLIES);
					
			rs=pst.executeQuery();
					
					while(rs.next()) {
						supplies.add(new Supply(rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_remaining")));
		
					}
			
			
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return supplies;
	
	}
	
	private void BackupDatabase(BackupRestoreDialog dlgBackupRestore, String savePath) {
		
		thread=new Thread(new Runnable() {

			@Override
			public void run() {
				try {
				//	path=file.getAbsolutePath();
					
					File file=new File("");
					String dumpPath=file.getAbsolutePath() +"\\src\\main\\resources\\bin\\mysqldump";
					//String dumpPath="C:\\Users\\philip\\eclipse-workspace\\COA-main.zip_expanded\\COA-main\\src\\main\\resources\\bin\\mysqldump";
					
					String execute= dumpPath  + " -h " + connect.getDBHOST() + " --port " +
					connect.getDBPORT() + " -u " + connect.getUSER() + " --add-drop-database -B " +
					connect.getDBNAME() + " -r \"" + new File("").getAbsolutePath() +"\\db.sql";
					
					Process process=Runtime.getRuntime().exec(execute);
					
					int i=process.waitFor();
					
					if(i==0) {
						dlgBackupRestore.getLblProcess().setText("Backup Complete!");
						toZip(new File("db.sql"),savePath);
						dlgBackupRestore.dispose();
						
					}
					else {
						JOptionPane.showMessageDialog(dlgBackupRestore, "Backup Error!", "", JOptionPane.ERROR_MESSAGE);
						dlgBackupRestore.dispose();
					}
				}catch(IOException | InterruptedException e) {
					JOptionPane.showMessageDialog(dlgBackupRestore, "Backup Error!", "", JOptionPane.ERROR_MESSAGE);
					dlgBackupRestore.dispose();
					e.printStackTrace();
				}
				File fileDB=new File("db.sql");
				fileDB.delete();
				
			}
			
			
			
			
		});
		
		thread.start();
		
	}
	
	private String toNameFile( String name) {
		DateTimeFormatter df=DateTimeFormatter.ofPattern("MMMM_dd_yyyy_hh_mm_ss_a");
		LocalDateTime date=LocalDateTime.now();
		
		String fileName=df.format(date);
		
		return name + "\\" + connect.getDBNAME() +"_"+ fileName + ".zip";
	}
	
	private void toZip(File filetoZip, String path) throws ZipException {
		ZipFile zip=new ZipFile(path);
		ZipParameters zipParam=new ZipParameters();
		zipParam.setCompressionMethod(CompressionMethod.DEFLATE);
		zipParam.setCompressionLevel(CompressionLevel.NORMAL);
		zip.addFile(filetoZip,zipParam);
	}
	
	private void restoreDatabase(BackupRestoreDialog dlgBackupRestore,String zipPath) {
		thread=new Thread(new Runnable() {

			@Override
			public void run() {
			
				
				try {
					toUnzip(zipPath,new File("").getAbsolutePath() +"\\src\\main\\resources\\db");
					
					File file=new File("");
					String dumpPath=file.getAbsolutePath() +"\\src\\main\\resources\\bin\\mysql ";
					String cmdPath="C:\\Windows\\system32\\cmd.exe ";
					String source=file.getAbsolutePath() +"\\src\\main\\resources\\db\\db.sql";
					
//					String[] execute= {cmdPath,"/c",dumpPath ,"--host=",connect.getDBHOST(),"--protocol=" +"tcp","--port=",connect.getDBPORT(), " --user="+connect.getUSER() , " --password=",connect.getPASS()," --database="+connect.getDBNAME()," < " ,
//					source};
			
					//credits to https://mariadb.com/kb/en/configuring-mariadb-for-remote-client-access/ 
					//https://www.javaartifacts.com/restore-mysql-database-backup-using-java/
					
					String execute= cmdPath+"/c"+dumpPath +" --host="+connect.getDBHOST()+" --protocol=" +"tcp"+" --port="+
					connect.getDBPORT()+ " --user="+connect.getUSER() + " --password="+connect.getPASS()+" --database="+connect.getDBNAME()+" < " +source;
					
					
//					ProcessBuilder processBuilder=new ProcessBuilder(execute);
//					
//					Process process=processBuilder.start();
//					StreamRender outputstdout=new StreamRender(process.getInputStream(),StreamRender.STDOUT);
//					outputstdout.start();
//					StreamRender outputstderr=new StreamRender(process.getErrorStream(),StreamRender.STDERR);
//					outputstderr.start();
//			
//					
//					process.waitFor();
//					if(process.exitValue()==0) {
//						dlgBackupRestore.getLblProcess().setText("Restore Complete!");
//						dlgBackupRestore.dispose();
//					
//				}
//				else {
//						JOptionPane.showMessageDialog(dlgBackupRestore, "Restore Error!", "", JOptionPane.ERROR_MESSAGE);
//						dlgBackupRestore.dispose();
//						
//					}
					
									
					Process runtimeProcess = Runtime.getRuntime().exec(execute);
					InputStream stderr = runtimeProcess.getInputStream();
					InputStreamReader isr = new InputStreamReader(stderr);
					BufferedReader br = new BufferedReader(isr);
					String msg = null;
					while ( (msg = br.readLine()) != null)
					System.out.println(msg);
					
					
					int processComplete = runtimeProcess.waitFor();
					if (processComplete == 0) {
						dlgBackupRestore.getLblProcess().setText("Restore Complete!");
						dlgBackupRestore.dispose();
						displayTable();
						
					}
					else {
					InputStream stdmsg = runtimeProcess.getErrorStream();
					InputStreamReader isrm = new InputStreamReader(stdmsg);
					BufferedReader brm = new BufferedReader(isrm);
					JOptionPane.showMessageDialog(dlgBackupRestore, "Restore Error!", "", JOptionPane.ERROR_MESSAGE);
					dlgBackupRestore.dispose();
					String msgex = null;
					System.out.println("----ERROR----");
					while ( (msgex = brm.readLine()) != null)
					System.out.println(msgex);
					System.out.println("----ERROR----");
					
					}
					
					

					
					
						
					
				
				}catch(IOException | InterruptedException e) {
					JOptionPane.showMessageDialog(dlgBackupRestore, "Restore Error!", "", JOptionPane.ERROR_MESSAGE);
					
					e.printStackTrace();
					dlgBackupRestore.dispose();
				}
				File fileDB=new File("db.sql");
				fileDB.delete();
				}
			
			
			
			
				});
		
				thread.start();
	
		
	}
	private void toUnzip(String zipPath, String output) throws ZipException {
		 ZipFile zip=new ZipFile(zipPath);
		 if (!zip.isEncrypted()) {
			 zip.extractAll(output);
	        }
		// zip.extractAll(output);
	}
	
}
