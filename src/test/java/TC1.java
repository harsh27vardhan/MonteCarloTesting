import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.HomePage;
import pom.LoginPage;

public class TC1 extends BaseClass {
	@Test
	public void loadPage() throws FileNotFoundException, IOException {
		HomePage hp = new HomePage(driver);
		hp.signup();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(readFile.getData("email"));
		lp.setPass(readFile.getData("password"));
		lp.clickLoginBtn();
	}
}
