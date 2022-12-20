package controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileFilter;

import model.Host;
import model.QuarterlyReport;
import model.Supply;
import model.Transaction;
import model.connection.DBConnection;
import model.interfaces.SQLStatements;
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
	private Host host;
	@SuppressWarnings("rawtypes")
	private List<QuarterlyReport> quarterlyReports;
	private InventoryInputDialog dlgInventoryInput;
	private InputControl inputController;
	private String action;
	private JFileChooser fileChooser;
	private Thread thread;
	private String path,savePath;
	
	File file;
	
	public InventoryControl(Host host, Supply supply, InventoryForm frmInventory) {
		this.host=host;
		connect=new DBConnection();
		
		connect.setDBHost(this.host.getHost());
		
		connect.connectDB();
		
		sqlConn=connect.getSQLConn();
		
		
		this.supply=supply;
		this.frmInventory=frmInventory;
		
		
			clearTransaction();
			displayTable();
		
		
		this.frmInventory.getBtnNewItem().addActionListener((ActionEvent e)->{showInputDialog();});
		
		
		
		//show popupmenu
		this.frmInventory.getBtnPrint().addMouseListener(new PopupListener());
		
		this.frmInventory.getBtnBackup().addMouseListener(new BackupListener());
		
		this.frmInventory.getBtnDelete().addActionListener((ActionEvent e)->{deleteItem();});
		
		this.frmInventory.getBtnUpdate().addActionListener((ActionEvent e)->{showUpdateDialog();});
		
		this.frmInventory.getBtnAdd().addActionListener((ActionEvent e)->{showAddTransactionDialog();});
		
		this.frmInventory.getBtnRequest().addActionListener((ActionEvent e)->{showRequestTransactionDialog();});
		
		this.frmInventory.getTablePanel().getTable().addMouseListener(new TablePanelListener());
	
		this.frmInventory.getPrintLog().addActionListener((ActionEvent e)->{printInventoryLog();});
		
		this.frmInventory.getPrintReport().addActionListener((ActionEvent e)->{printInventoryReports();});
		
		this.frmInventory.getBackup().addActionListener((ActionEvent e)->{ showBackupFileChooser();});
		
		this.frmInventory.getRestore().addActionListener((ActionEvent e)->{showRestoreFileChooser();});
		
	}
	private void showRestoreFileChooser() {
		try {
			fileChooser=new JFileChooser();
			fileChooser.setFileFilter(new FileFilter() {

				@Override
				public boolean accept(File file) {
					String name=file.getName();
					return file.isDirectory() || name.endsWith(".sql");
				}
			
				@Override
				public String getDescription() {
					return "SQL";
				}
							
							
			});
			
			int click=fileChooser.showOpenDialog(frmInventory);
			 file=fileChooser.getSelectedFile();
			
			if(click==JFileChooser.APPROVE_OPTION) {
				
				path=file.getCanonicalPath();
				
				if(JOptionPane.showConfirmDialog(frmInventory, "Are you sure to restore?", 
				"Restore",JOptionPane.YES_NO_OPTION ,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION) {
					
					restoreDatabase(path);
					
				}
				
			}
				
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, e,"IO Error", JOptionPane.ERROR_MESSAGE);
			}
	}
	private void showBackupFileChooser() {
		fileChooser=new JFileChooser();
		
		file=new File("");
		fileChooser.setSelectedFile(new File(toNameFile("")));
		int click =fileChooser.showSaveDialog(frmInventory);
		
		if(click==JFileChooser.APPROVE_OPTION) {
			
			file=fileChooser.getSelectedFile();
			savePath=file.getParent();
			savePath=toNameFile(savePath);
			
			backupDatabase(savePath);
			
		}
		
	}
	private void showRequestTransactionDialog() {
		action="Consume";
		TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
		TransactionControl transControl=new TransactionControl(host,supply,dlgTransaction,action);	
	
		dlgTransaction.setVisible(true);
	}
	private void showAddTransactionDialog() {
		action="Add";
		TransactionDialog dlgTransaction=new TransactionDialog(frmInventory); 
		TransactionControl transControl=new TransactionControl(host,supply,dlgTransaction,action);		
		dlgTransaction.setVisible(true);
		
	}
	private void showUpdateDialog() {
		dlgInventoryInput=new InventoryInputDialog(frmInventory);
		inputController=new InputControl(host,supply,dlgInventoryInput);
		populate();
		dlgInventoryInput.getTxtID().setText(String.valueOf(supply.getItemNo()));
		dlgInventoryInput.getTxtItem().setText(supply.getItemName());
		dlgInventoryInput.getCbxUnit().getModel().setSelectedItem(supply.getUnit());
		dlgInventoryInput.getTxtAdded().setText(String.valueOf(supply.getQuantityAdded()));
		dlgInventoryInput.getTxtConsumed().setText(String.valueOf(supply.getQuantityConsumed()));
		dlgInventoryInput.getTxtRemaining().setText(String.valueOf(supply.getRemainingQuantity()));
		dlgInventoryInput.setAction("Update");
		dlgInventoryInput.setVisible(true);
		
	}
	private void showInputDialog() {
		
		dlgInventoryInput=new InventoryInputDialog(frmInventory);
		inputController=new InputControl(host,supply,dlgInventoryInput);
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
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);	
		}catch(NullPointerException e) {
			JOptionPane.showMessageDialog(null, e,"NullPointer Error",JOptionPane.ERROR_MESSAGE);	
		}
	}
	
	//get selected data from table
	private void getTableData() {
		
		int row=frmInventory.getTablePanel().getTable().convertRowIndexToModel(frmInventory.getTablePanel().getTable().getSelectedRow());
		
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
			JOptionPane.showMessageDialog(null, e,"SQL Error", JOptionPane.ERROR_MESSAGE);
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
				JOptionPane.showMessageDialog(null, e,"SQL Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	
	private void refreshTableData() {
		
		try {
			pst=sqlConn.prepareStatement(CON_TBLSUPPLIES_SORTEDBY_ITEMID);
			rs=pst.executeQuery();
			frmInventory.getTableModel().setRowCount(0);
			while(rs.next()) {
				frmInventory.getTableModel().addRow(new Object[] {
						rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getInt("qty_added"),rs.getInt("qty_consumed"),rs.getInt("qty_remaining")});
				
				
			}
			frmInventory.getTablePanel().getTable().repaint();
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"",JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void printInventoryLog() {
		try {
		
		transactions=new ArrayList<>();
		String date="";	
		String[] options= {"","All","January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		JComboBox<String> option=new JComboBox<>(options);
		JOptionPane.showMessageDialog(null,option,"Select Month",JOptionPane.QUESTION_MESSAGE);
		
			
		
		if (option.getSelectedItem().equals("All")) {
			pst=sqlConn.prepareStatement(CON_TBLTRANSACTION);
			
			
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
			
			rs=pst.executeQuery();
			while(rs.next()) {
			date=rs.getInt("month") + "/" + rs.getInt("day") + "/" +rs.getInt("year");
			transactions.add(new Transaction(rs.getInt("trans_id"),rs.getInt("item_id"),rs.getString("item") ,rs.getString("unit"),rs.getString("action"),
					rs.getInt("quantity"),date,rs.getString("entity")));
			
			}
			generateInventoryLog(transactions);
		}
			
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, e,"FileNotFound Error",JOptionPane.ERROR_MESSAGE);
			
		} catch (JRException e) {
			JOptionPane.showMessageDialog(null, e,"JasperReport Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}
	private void generateInventoryLog(List<Transaction> transactions) throws FileNotFoundException, JRException {
		
		DefaultJasperReportsContext context = DefaultJasperReportsContext.getInstance();
		JRPropertiesUtil.getInstance(context).setProperty("net.sf.jasperreports.xpath.executer.factory",
		    "net.sf.jasperreports.engine.util.xml.JaxenXPathExecuterFactory");
		
		JRBeanCollectionDataSource itms=new JRBeanCollectionDataSource(transactions);
		
		Map<String,Object> parameters=new HashMap<>();
		parameters.put("InvLogsBean", itms);
		
	
			//InputStream input=new FileInputStream(new File("").getAbsolutePath()+"\\src\\main\\resources\\reports\\InventoryLogs.jrxml");
			
			try (InputStream input = getClass().getResourceAsStream("/reports/InventoryLogs.jrxml")) {
				JasperDesign jDesign=JRXmlLoader.load(input);
				
				JasperReport jReport=JasperCompileManager.compileReport(jDesign);
				
				JasperPrint jPrint=JasperFillManager.fillReport(jReport, parameters,new JREmptyDataSource());
				
				JasperViewer.viewReport(jPrint,false);
			} catch (FileNotFoundException e) {
				JOptionPane.showMessageDialog(null, e,"FileNotFound Error",JOptionPane.ERROR_MESSAGE);
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, e,"IO Error",JOptionPane.ERROR_MESSAGE);
			}
			
			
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
		} catch (FileNotFoundException  e) {
				JOptionPane.showMessageDialog(null, e,"FileNotFound Error",JOptionPane.ERROR_MESSAGE);
			
		
		} catch (JRException e) {
			JOptionPane.showMessageDialog(null, e,"JRException Error",JOptionPane.ERROR_MESSAGE);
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
		
	
		//	InputStream input=new FileInputStream(new File("").getAbsolutePath()+"\\src\\main\\resources\\reports\\InventoryReports.jrxml");
			
			try (InputStream input = getClass().getResourceAsStream("/reports/InventoryReports.jrxml")) {
				JasperDesign jDesign=JRXmlLoader.load(input);
				
				JasperReport jReport=JasperCompileManager.compileReport(jDesign);
				
				JasperPrint jPrint=JasperFillManager.fillReport(jReport, parameters,new JREmptyDataSource());
				
				JasperViewer.viewReport(jPrint,false);
			} catch (FileNotFoundException e) {
				JOptionPane.showMessageDialog(null, e,"FileNotFound Error",JOptionPane.ERROR_MESSAGE);
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, e,"IO Error",JOptionPane.ERROR_MESSAGE);
			}
			
			
	}
	
	
	public List<Transaction> getTransactions(){
		
		transactions=new ArrayList<>();
		try {
		
		
		pst=sqlConn.prepareStatement(CON_TBLTRANSACTION);
		rs=pst.executeQuery();
				
			while (rs.next()) {
				transactions.add(new Transaction(rs.getInt("item_id"),rs.getString("item"),rs.getString("unit"),rs.getString("action"),rs.getInt("quantity"),rs.getInt("month"),rs.getInt("year")));
				
				}
			
			}catch(SQLException e) {
				JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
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
			
			
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
		}
		return supplies;
	
	}
	
	private void backupDatabase(String savePath) {
		 
		 thread=new Thread(new Runnable() {

			@Override
			public void run() {
				try {
				
				//	final String dumpPath=new File("").getAbsolutePath() +"\\src\\main\\resources\\bin\\mysqldump";
					
					
					final String dumpPath= getFolderPath("bin") + "\\mysqldump ";
					
					
					
					
					String execute= dumpPath  + " -h " + connect.getDBHost() + " --port " +
					connect.getDBPORT() + " -u " + connect.getUSER() + " --add-drop-database -B " +
					connect.getDBNAME() + " -r \"" + savePath;
					
					Process process=Runtime.getRuntime().exec(execute);
					
					int processComplete=process.waitFor();
					
					if(processComplete==0) {
						System.out.println("Backup Complete!");
						JOptionPane.showMessageDialog(frmInventory, "Backup Complete!","Backup",JOptionPane.INFORMATION_MESSAGE);
						//toZip(new File("db.sql"),savePath);
						
						
					}
					else {
						JOptionPane.showMessageDialog(frmInventory, "Backup Error!", "", JOptionPane.ERROR_MESSAGE);
						;
					}
				}catch(IOException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "IO Error", JOptionPane.ERROR_MESSAGE);
					
					
				} catch (InterruptedException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "Interruption Error", JOptionPane.ERROR_MESSAGE);
				} catch (URISyntaxException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "URISyntax Error", JOptionPane.ERROR_MESSAGE);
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
		
		return name + "\\" + connect.getDBNAME() +"_"+ fileName + ".sql";
	}
	
//	private void toZip(File filetoZip, String path) throws ZipException {
//		ZipFile zip=new ZipFile(path);
//		ZipParameters zipParam=new ZipParameters();
//		zipParam.setCompressionMethod(CompressionMethod.DEFLATE);
//		zipParam.setCompressionLevel(CompressionLevel.NORMAL);
//		zip.addFile(filetoZip,zipParam);
//	}
	
	private void restoreDatabase(String zipPath) {
		
		 thread=new Thread(new Runnable() {

			@Override
			public void run() {
			
				
				try {
				//	toUnzip(zipPath,new File("").getAbsolutePath() +"\\src\\main\\resources\\db");
				//	toUnzip(zipPath,getFolderPath("db").toString());
					
//					file=new File("");
//					final String mysqlPath=file.getAbsolutePath() +"\\src\\main\\resources\\bin\\mysql";
					final String mysqlPath=getFolderPath("bin") + "\\mysql ";
					final String cmdPath="C:\\Windows\\system32\\cmd.exe ";
					
					
					//final String source=file.getAbsolutePath() +"\\src\\main\\resources\\db\\db.sql";
					//final String source=getFolderPath("db") + "\\db.sql";
					final String source=zipPath;
					
					
					
//					String[] execute= {cmdPath,"/c",dumpPath ,"--host=",connect.getDBHOST(),"--protocol=" +"tcp","--port=",connect.getDBPORT(), " --user="+connect.getUSER() , " --password=",connect.getPASS()," --database="+connect.getDBNAME()," < " ,
//					source};
			
					//credits to https://mariadb.com/kb/en/configuring-mariadb-for-remote-client-access/ 
					//https://www.javaartifacts.com/restore-mysql-database-backup-using-java/
					
					String execute= cmdPath+"/c"+mysqlPath +" --host="+connect.getDBHost()+" --protocol=" +"tcp"+" --port="+
					connect.getDBPORT()+ " --user="+connect.getUSER() + " --password="+connect.getPASS()+" --database="+connect.getDBNAME()+" < " +source;
					
					System.out.println(execute);
										
					
									
					Process runtimeProcess = Runtime.getRuntime().exec(execute);
					InputStream stderr = runtimeProcess.getInputStream();
					InputStreamReader isr = new InputStreamReader(stderr);
					BufferedReader br = new BufferedReader(isr);
					String msg = null;
					while ( (msg = br.readLine()) != null)
					System.out.println(msg);
					
					try {
						br.close();
					} catch (IOException e) {
						
						JOptionPane.showMessageDialog(null, e,"IO Error",JOptionPane.ERROR_MESSAGE);
					}
					
					int processComplete = runtimeProcess.waitFor();
					if (processComplete == 0) {
						System.out.println("Restore Complete!");
						JOptionPane.showMessageDialog(frmInventory, "Restore Complete!","Restore",JOptionPane.INFORMATION_MESSAGE);
						
						refreshTableData();
						
						
						
					}
					else {
					InputStream stdmsg = runtimeProcess.getErrorStream();
					InputStreamReader isrm = new InputStreamReader(stdmsg);
					BufferedReader brm = new BufferedReader(isrm);
					JOptionPane.showMessageDialog(frmInventory, "Restore Error!", "", JOptionPane.ERROR_MESSAGE);
					
					String msgex = null;
					System.out.println("----ERROR----");
					while ( (msgex = brm.readLine()) != null)
					System.out.println(msgex);
					JOptionPane.showMessageDialog(frmInventory, msgex, "", JOptionPane.ERROR_MESSAGE);
					System.out.println("----ERROR----");
					
					try {
						brm.close();
					} catch (IOException e) {
						JOptionPane.showMessageDialog(null, e,"IO Error",JOptionPane.ERROR_MESSAGE);
					}
					}
					
					

					
					
						
					
				
				}catch(IOException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "IO Error", JOptionPane.ERROR_MESSAGE);
					
					
				} catch (InterruptedException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "Interruption Error", JOptionPane.ERROR_MESSAGE);
				} catch (URISyntaxException e) {
					JOptionPane.showMessageDialog(frmInventory, e, "URISyntax Error", JOptionPane.ERROR_MESSAGE);
				}
				File fileDB=new File("db.sql");
				fileDB.delete();
				}
			
			
			
			
				});
		
				thread.start();
	
		
	}
//	private void toUnzip(String zipPath, String output) throws ZipException {
//		 ZipFile zip=new ZipFile(zipPath);
//		
//		 zip.extractAll(output);
//	}
	
	 private void clearTransaction() {
		 int year=LocalDate.now().getYear();
		 try {
			 pst=sqlConn.prepareStatement(DELETE_TRANSACTION);
			 pst.setInt(1, year);
			pst.executeUpdate();
			 
			 
			 
		 }catch(SQLException e) {
				JOptionPane.showMessageDialog(null, e,"SQL Error",JOptionPane.ERROR_MESSAGE);
			}
	 }
	 //https://stackoverflow.com/questions/11012819/how-can-i-access-a-folder-inside-of-a-resource-folder-from-inside-my-jar-file
	 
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
	 
	 private class TablePanelListener extends MouseAdapter{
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
	 }
	 private class BackupListener extends MouseAdapter{
	 @Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==1){
	            frmInventory.getPopBackup().show(e.getComponent(), e.getX(), e.getY());
	            }
		}
	 }
	 private class PopupListener extends MouseAdapter{
		 @Override
		 public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==1){
		            frmInventory.getPopUp().show(e.getComponent(), e.getX(), e.getY());
		            }
			}
	 }
	
}
