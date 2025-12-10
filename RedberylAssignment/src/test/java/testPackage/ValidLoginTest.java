package testPackage;

import org.testng.annotations.Test;

import elementRepo.LoginPage;
import genericLibrary.BaseTest;
import genericLibrary.Flib;

public class ValidLoginTest extends BaseTest {

	@Test
	public void validLoginTC()
	{
		String email = Flib.readDataFromExcel(EXCEL_PATH, "validcreds", 1, 0);
		String password = Flib.readDataFromExcel(EXCEL_PATH, "validcreds", 1, 1);
		
		
		LoginPage lp = new LoginPage();
		lp.getEmailTextBox().sendKeys(email);
		lp.getPasswordTextBox().sendKeys(password);
		lp.getLoginButton().click();
	}
}
