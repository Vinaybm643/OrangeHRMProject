package JavaUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
  private static ThreadLocal<WebDriver> driver= new ThreadLocal<>();

	public WebDriver initDriver() {
  driver.set(new ChromeDriver());
   driver.get().manage().window().maximize();
   return driver.get();


	}
	
	public WebDriver getDriver() {
		return driver.get();
	}
	public void quitDriver() {
        if (driver!= null) {
            driver.get().quit();
            driver.remove();
           
          
        }
    }
}
