package Assertion;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
//import static org.junit.Assert.assertTrue;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert {
private String driver;

@Test
 public void main() throws InterruptedException {
	assertNull(driver,"it does not contain null ");
	System.out.println("it contains null");
	String expected_url ="https://demowebshop.tricentis.com/";
	ChromeDriver driver = new ChromeDriver();
	assertNotNull(driver,"contain null");
	System.out.println();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	String actual_url = driver.getCurrentUrl();
	assertEquals(actual_url, expected_url);
	//assertNotEquals(actual_url, expected_url);
	
	
	System.out.println("I am in dws");
	WebElement excellent = driver.findElement(By.id("pollanswer-1"));
	excellent.click();
	//assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
	assertFalse(excellent.isSelected(),"\"Excellent radio button is not selected\"");
	System.out.println("Excellent radio button is not selected");
	
	
}

}
