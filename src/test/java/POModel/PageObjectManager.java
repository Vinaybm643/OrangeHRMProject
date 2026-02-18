package POModel;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	public WebDriver driver;
	public LoginPOM login;

	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}

	public LoginPOM verifyLogin() {
		if (login == null) {

			login = new LoginPOM(driver);
		}
		return login;

	}

}
