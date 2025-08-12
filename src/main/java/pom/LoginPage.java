package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id="customer[email]")
	private WebElement emailInp;
	@FindBy(id="customer[password]")
	private WebElement passwordInp;
	@FindBy(xpath="//*[@id=\"customer_login\"]/div[1]/button/span[1]")
	private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void setEmail(String email) {
		emailInp.sendKeys(email);
	}
	public void setPass(String pass) {
		passwordInp.sendKeys(pass);
	}
	public void clickLoginBtn() {
		loginBtn.click();
	}
}
