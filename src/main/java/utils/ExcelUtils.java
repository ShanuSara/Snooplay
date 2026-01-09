package utils;



import java.io.FileInputStream;



import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ExcelUtils 
{
	public static String getCellValue(String x1, String Sheet, int r, int c)
	{
		try
		{
			FileInputStream file=new FileInputStream(x1);	//path
			XSSFWorkbook wb=new XSSFWorkbook(file);			//to get workbook
			XSSFCell cell=wb.getSheet(Sheet).getRow(r).getCell(c); //to get cell details

			
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else
			{
				return cell.getRawValue();
			}
		} 
		catch(Exception e)
		{
			return "";
		}
	}

	public static int getRowCount(String x1,String Sheet)
	{
		try
		{
			FileInputStream file=new FileInputStream(x1);	//path
			XSSFWorkbook wb=new XSSFWorkbook(file);			//to get workbook
			return wb.getSheet(Sheet).getLastRowNum();
		} 
		catch(Exception e)
		{
			return 0;
		}
	}
}