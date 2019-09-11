package servicos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Driver {
	
	protected  static WebDriver driver;
	
	public static WebDriver getInstance() {
		if (driver == null) {
			//configurações google chrome
//			String caminhoDriverChrome = System.getProperty("user.dir") + "\\src\\main\\recursos\\chromedriver\\chromedriver.exe";
//			System.setProperty("webdriver.chrome.driver", caminhoDriverChrome);
//			driver = new ChromeDriver();
			
//			driver.manage().window().maximize();
			
			//configurações internet explorer
//			String caminhoDriverIE = System.getProperty("user.dir") + "\\src\\main\\recursos\\iedriver\\IEDriverServer.exe";
//			System.setProperty("webdriver.ie.driver", caminhoDriverIE);
//			driver = new InternetExplorerDriver();
			
			//configurações geckodriver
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
