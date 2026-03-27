package Assertion;


import static org.junit.Assert.assertNull;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softassert {
	private String driver;

	@Test
	public void main() throws InterruptedException {
		SoftAssert soft=new SoftAssert();
	    soft.assertNull(driver,"it does not contain null ");
		System.out.println("it contains null");
		String expected_url ="https://demowebshop.tricentis.com/";
		ChromeDriver driver = new ChromeDriver();
	    soft.assertNotNull(driver,"contain null");
		System.out.println();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_url = driver.getCurrentUrl();
		soft.assertEquals(actual_url, expected_url);
		soft.assertNotEquals(actual_url, expected_url);
		
		
		System.out.println("I am in dws");
		WebElement excellent = driver.findElement(By.id("pollanswer-1"));
		excellent.click();
		//assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
		soft.assertFalse(excellent.isSelected(),"\"Excellent radio button is not selected\"");
		
		System.out.println("Excellent radio button is not selected");
		soft.assertAll();
		Thread.sleep(1000);
		driver.close();
		
		


}
}
