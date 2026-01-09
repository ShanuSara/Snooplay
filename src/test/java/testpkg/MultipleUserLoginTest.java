package testpkg;


import org.testng.annotations.Test;

import basepkg.BaseClass;
import utils.ExcelUtils;


public class MultipleUserLoginTest extends BaseClass
{
		@Test
		public void verifyLogin() throws Exception 
		{
			System.out.println("-----MULTIPLE USER LOGIN------");

			//Reading the data from excel file by a specified path
			String x1="E:\\SnooplayLogin.xlsx";     //Excel path
			String Sheet="Login";                  //SheetName in excel

			int rowCount = ExcelUtils.getRowCount(x1, Sheet);
			
			for (int i=1;i<=rowCount;i++)			
			{
				String UserName=ExcelUtils.getCellValue(x1,Sheet,i,0);
				System.out.println("User name is :  "+UserName );
				
				String pswd=ExcelUtils.getCellValue(x1,Sheet,i,1);
				System.out.println("Password is :   "+pswd);

				UserLog.setvalues(UserName, pswd);
				UserLog.ClickLoginBtn();
			}
		}
}