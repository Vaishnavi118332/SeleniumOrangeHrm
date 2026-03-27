package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Realtimeproperties {
	

	public static RemoteWebDriver driver;
	@Test
	public void login() throws InterruptedException , IOException{
		Properties prop = new Properties();
		FileInputStream fls= new FileInputStream("./src/test/resources/Configuration.properties") ;
		
		
	}
		
 
	}


