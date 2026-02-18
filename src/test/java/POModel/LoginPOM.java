package POModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPOM {
	WebDriver driver;

	public LoginPOM(WebDriver driver) {

		this.driver = driver;
	}

	private By username = (By.xpath("//input[@name='username']"));
	private By password = (By.xpath("//input[@name='password']"));
	private By click = (By.xpath("//button[@type='submit']"));
	
	
	public void getUrl() {
		driver.get("https://opensource-demo.orangehrmlive.com");
	}

	public void loginUserName(String user1) {
		driver.findElement(username).sendKeys(user1);
	}

	public void loginPassword(String pass1) {

		driver.findElement(password).sendKeys(pass1);

	}

	public void loginClick() {
		driver.findElement(click).click();
	}

	
	
}
