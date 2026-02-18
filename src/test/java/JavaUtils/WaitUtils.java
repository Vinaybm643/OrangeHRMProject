package JavaUtils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	public WebDriver driver;
	WebDriverWait wait;
	public WaitUtils(WebDriver driver) {
		this.driver=driver;
	}

	public void waitUtil() {
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void waitlogoutclick() {
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='trigger-link  ']")));
		
	}
}
