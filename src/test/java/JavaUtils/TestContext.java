package JavaUtils;

import org.openqa.selenium.WebDriver;

import POModel.PageObjectManager;

public class TestContext {
	public WebDriver driver;
	public PageObjectManager PageOM;
	public WaitUtils wait;
	public DriverFactory driverf;
	
	public TestContext() {
		 driverf=new DriverFactory();
		 
		 
	}
	public void initialize() {
		
		driver= driverf.initDriver();
		 PageOM= new PageObjectManager(driver);
		 
		  wait=new WaitUtils(driver);
		
	}
	public WebDriver getDriver() {
        return driver;
    }

}
