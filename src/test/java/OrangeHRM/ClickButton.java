package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ClickButton {
	@Test
	public void Click() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='oxd-select-text oxd-select-text--active'][1]")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.name("username")).sendKeys("Admin");
        Thread.sleep(2000);
        driver.findElement(By.name("password")).sendKeys("admin123");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//li [@class='oxd-main-menu-item-wrapper']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("Neha");
        Thread.sleep(2000)
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Vaish");
        Thread.sleep(2000);
        driver.findElement(By.xpath("class=\"oxd-select-text oxd-select-text--active\"")).click();
        
         driver.findElement(By.xpath("//div[@class='oxd-select-text-input']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("Vaish");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("Neha@118");
        Thread.sleep(2000);
        driver.findElement(By.xpath("class=\"oxd-input oxd-input--active\"")).sendKeys("Neha@118");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("class=\"oxd-button oxd-button--medium oxd-button--secondary\"")).click()
        
        
        
		
	}
	

}
