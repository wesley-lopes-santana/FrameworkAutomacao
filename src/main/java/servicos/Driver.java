package servicos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Driver {
	
	protected  static WebDriver driver;
	
	public static WebDriver getInstance() {
		if (driver == null) {
			//configurações Firefox
			String caminhoDriverGecko = System.getProperty("user.dir") + "\\src\\main\\recursos\\geckodriver\\geckodriver.exe";
			System.setProperty("webdriver.gecko.driver", caminhoDriverGecko);
			driver = new FirefoxDriver();
			
			driver.manage().window().maximize();
		}
		return driver;
	}
		

	public static void encerraDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
