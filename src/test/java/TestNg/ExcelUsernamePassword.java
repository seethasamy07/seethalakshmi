package TestNg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.HCL.basePackage.BaseClass;

public class ExcelUsernamePassword extends BaseClass {
	public static Object[][] getExcelData(String filePath, String sheetName) {

		try {
			FileInputStream fis = new FileInputStream(filePath);
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sheet = wb.getSheet(sheetName);
			 if (sheet == null) {
		            throw new RuntimeException("Sheet Name '" + sheetName + "' not found!");
		        }
			int rows = sheet.getPhysicalNumberOfRows();
			int cells = sheet.getRow(0).getPhysicalNumberOfCells();

			Object[][] data = new Object[rows][cells];

			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < cells; j++) {
					data[i][j] = sheet.getRow(i).getCell(j).toString();
				}
			}

			wb.close();
			fis.close();
			return data;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@DataProvider(name = "loginData")
	public Object[][] loginDataProvider() {
		return ExcelUsernamePassword.getExcelData("C:\\Users\\DELL\\Documents\\Username Password.xlsx", "Sheet");

	}

	@Test(dataProvider = "loginData")
	public void validLoginDetails(String username, String password) throws Exception {

		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(username);
		lp.Password.sendKeys(password);
		lp.loginbtn.click();
	}
}
