package driver;

import org.openqa.selenium.WebDriver;

public class driverFactory {
	
        ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
        private driverFactory() {
       	 
        }
        
        private static driverFactory instance = new driverFactory();
        
        public static driverFactory getInstance() {
        	return instance;
        }
        
        public void setDriver(WebDriver driverObj) {
        	driver.set(driverObj);
        }

        public WebDriver getDriver() {
        	return driver.get();
        }
}
    
