package Basics;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Timeout {
			@Test(timeOut=2000)
		public void CreateAcoount() throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.iplt20.com/teams/chennai-super-kings");
			Thread.sleep(1000);
			driver.close();
//			fail("Account is not created");
			
		}
		@Test(dependsOnMethods = "CreateAcoount")
		public void UpadateAccount() {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.mumbaiindians.com/");
			driver.close();
		
			
		}
		@Test (dependsOnMethods = {"CreateAcoount","UpadateAccount"})
		public void DeleteAccount() {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.iplt20.com/teams/royal-challengers-bengaluru");
			driver.close();
			


	}

}
