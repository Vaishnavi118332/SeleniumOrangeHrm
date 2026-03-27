package listeners;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dashboard {
	
		@Test(priority = 0)
		public void main1() {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
			
		}
			@Test(priority = 1)
			public void main2() {
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.get("https://www.mumbaiindians.com/");
				driver.close();
			
				
			

		}
			
			
				@Test (priority = 2,dependsOnMethods = "main2")
				public void main3() {
					ChromeDriver driver = new ChromeDriver();
					driver.manage().window().maximize();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
					driver.get("https://www.royalchallengers.com/");
					driver.close();
					


			}


	

	
}
