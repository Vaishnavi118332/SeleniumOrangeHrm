package Basics;

import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import com.beust.jcommander.Parameters;

public class Parameterization {
	public static WebDriver driver;
	//@ Parameters("Hy")
	@ Test
	public void main1(String browser) {
		if(browser.equalsIgnoreCase(browser)){
			driver=new ChromeDriver();
			
			
		}
		if(browser.equalsIgnoreCase("edge")){
			driver=new EdgeDriver();
	}
		if(browser.equalsIgnoreCase("Firefox")){
			driver=new FirefoxDriver();


	}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		//driver.findElement(By.id("Email")).sendKeys("Neha@")
}
}
