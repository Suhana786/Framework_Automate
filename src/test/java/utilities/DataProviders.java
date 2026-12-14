package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
		
		public String[][] getData() throws IOException {
		
		//storing xl file path into a variables
		
		String path = ".\\testData\\Opencart_LoginData.xlsx";
		
		//creating object for utilities class bcz we have to use utilities methods to use data from excel sheet
		
		ExcelUtility util = new ExcelUtility(path);
		
		int totalrows=util.getRowCount("Sheet1");
		int totalcol=util.getCellCount("Sheet1",1) ;
		
		String logindata[][]= new String[totalrows][totalcol];
		
		for(int i=1;i<=totalrows;i++) {
			
			for(int j=0 ;j<totalcol;j++) {
				
				logindata[i-1][j]=util.getCellData("Sheet1",i,j) ;// we have given i-1 bcx array index will start from zero
				
				
			}
			
			
		}
		
		
		return logindata;
		
		
	}
	
	
	//data provider2
	//data provider3
		
	
	
	
		
		
		
		
	}
		
		
	


