import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataReaderApachePOI {
	public static void main(String[] args) throws Exception {
		File src = new File("C:\\Bootcamp_SeleniumTesting2026\\ApacheDataReader\\ApacheDataReader\\Git_Repo_For_Testing_2026.xlsx");
		FileInputStream fis = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet1 = new wb.getSheetAt(0);
		
		String data0 = sheet1.getRow(0).getCell(0).getStringCellValue();
		System.out.println("Data from Excel is :"+data0);
		
		String data1 = sheet1.getRow(0).getCell(1).getStringCellValue();
		System.out.println("Data from Excel is :"+data1);
		
		
		
		
		wb.close();
		
		
		
	}

}
