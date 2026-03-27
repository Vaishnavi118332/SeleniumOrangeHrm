package Pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class LoginModule {
	@Test
	public void main1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		Login log=new Login(driver);
		log=(Login) driver.findElement(By.id("value"));
	    log.username.sendKeys("Admin");
		log.password.sendKeys("admin123");
		log.login_button.click();
		
	}

}
