package Assigmentforassert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Hardassert4 {

    @Test
    public void verifyFooterLinksOpenInNewTab() throws InterruptedException {

        
        WebDriver driver = new ChromeDriver();

        
        driver.manage().window().maximize();

        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        
        driver.get("https://demowebshop.tricentis.com/");

        
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("neha123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Neha@123");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();

        
        List<WebElement> footerLinks = driver.findElements(By.xpath("//div[@class='footer']//a"));

        String mainWindow = driver.getWindowHandle();

        int expectedTabs = 1; 

       
        for (WebElement link : footerLinks) {

            String text = link.getText();

            if (!text.equalsIgnoreCase("RSS")) {

                expectedTabs++;

                
                String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
                link.sendKeys(clickLink);

                Thread.sleep(1000);
            }
        }

       
        Set<String> allWindows = driver.getWindowHandles();

        
        Assert.assertEquals(allWindows.size(), expectedTabs, "Tabs count mismatch!");

        
        for (String window : allWindows) {
            driver.switchTo().window(window);
            System.out.println(driver.getTitle());
        }

       
        driver.switchTo().window(mainWindow);

       
        driver.findElement(By.linkText("Log out")).click();

      
        driver.quit();
    }
}