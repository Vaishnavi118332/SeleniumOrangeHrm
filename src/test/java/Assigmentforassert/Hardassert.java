package Assigmentforassert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Hardassert {

    WebDriver driver;

    
    public void setup() {
        
        driver = new ChromeDriver();

       
        driver.manage().window().maximize();

       
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void verifyRadioButtonsWithHardAssert() {

        
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        
        WebElement excellent = driver.findElement(By.id("pollanswers-1"));
        excellent.click();

      
        Assert.assertTrue(excellent.isSelected(), "Excellent button is NOT selected");

       
        WebElement good = driver.findElement(By.id("pollanswers-2"));
        good.click();

        Assert.assertTrue(good.isSelected(), "Good button is NOT selected");

       
        WebElement poor = driver.findElement(By.id("pollanswers-3"));
        poor.click();

        Assert.assertTrue(poor.isSelected(), "Poor button is NOT selected");

        
        Assert.assertTrue(excellent.isEnabled(), "Excellent not clickable");
        Assert.assertTrue(good.isEnabled(), "Good not clickable");
        Assert.assertTrue(poor.isEnabled(), "Poor not clickable");

     
        driver.findElement(By.linkText("Log out")).click();

        
        Assert.assertTrue(driver.findElement(By.linkText("Log in")).isDisplayed(), 
                "Logout failed");
    }

    @AfterMethod
    public void tearDown() {
        
        driver.quit();
    }
}