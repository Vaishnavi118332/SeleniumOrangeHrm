package Basics;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreateDependency {
			@Test
		public void CreateAcoount() {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.chennaisuperkings.com/");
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
			driver.get("https://www.royalchallengers.com/");
			driver.close();
			


	}

}
