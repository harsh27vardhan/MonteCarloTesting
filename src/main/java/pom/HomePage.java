package pom;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath="//*[@id=\"block-template--24442062602528__collection-list-collection-1\"]/div[1]/img")
	private WebElement menSection;
	@FindBy(xpath="//*[@id=\"block-template--24442062602528__collection-list-collection-2\"]/div[1]/img")
	private WebElement womenSection;
	@FindBy(xpath="//*[@id=\"block-template--24442062602528__collection-list-collection-3\"]/div[1]/img")
	private WebElement boysSection;
	@FindBy(xpath="//*[@id=\"block-template--24442062602528__collection-list-collection-4\"]/div[1]/img")
	private WebElement girlsSection;
	@FindBy(id="pwr_src_m")
	private WebElement searchIcon;
	@FindBy(xpath="//*[@id=\"predictive-search-form\"]/input")
	private WebElement searchBar;
	@FindBy(xpath="//span[contains(text(),'Login/Signup')]")
	private WebElement loginBtn;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void gotoMenSection() {
		menSection.click();
	}
	public void gotoWomenSection() {
		womenSection.click();
	}
	public void gotoBoysSection() {
		boysSection.click();
	}
	public void gotoGirlsSection() {
		girlsSection.click();
	}
	public void search(String str) {
		searchIcon.click();
//		searchBar.sendKeys(str + Keys.ENTER);
	}
	public void signup() {
		loginBtn.click();
	}
	
}
