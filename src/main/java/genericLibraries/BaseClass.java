package genericLibraries;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	public WebDriver driver;
	public ReadDataPropertyFile readFile = new ReadDataPropertyFile();
	@BeforeMethod
	public void openApp() throws FileNotFoundException, IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(readFile.getData("url"));
	}
	
	@AfterMethod
	public void closeApp() {
		//driver.close();
	}
}
