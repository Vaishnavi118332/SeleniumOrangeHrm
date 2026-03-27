package Assigmentforassert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;

public class Hardassert5 {

    WebDriver driver;

    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void giftCardFlowTest() throws InterruptedException {

     
        driver.findElement(By.linkText("Log in")).click();

      
        driver.findElement(By.id("Email")).sendKeys("testuser@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("password");

        driver.findElement(By.xpath("//input[@value='Log in']")).click();

       
        String expectedTitle = "Demo Web Shop";
        Assert.assertEquals(driver.getTitle(), expectedTitle);

       
        driver.findElement(By.linkText("Gift Cards")).click();

       
        List<WebElement> giftCards = driver.findElements(By.xpath("//input[@value='Add to cart']"));

        for (WebElement card : giftCards) {
            try {
                card.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Skipped one product");
            }
        }

        
        driver.findElement(By.linkText("Shopping cart")).click();

    
        List<WebElement> cartItems = driver.findElements(By.xpath("//table[@class='cart']//tr"));

        Assert.assertTrue(cartItems.size() > 0, "Cart is empty!");

        
        List<WebElement> removeCheckbox = driver.findElements(By.name("removefromcart"));

        for (WebElement remove : removeCheckbox) {
            remove.click();
        }

        driver.findElement(By.name("updatecart")).click();

      
        WebElement emptyMsg = driver.findElement(By.xpath("//div[@class='order-summary-content']"));
        Assert.assertTrue(emptyMsg.getText().contains("Your Shopping Cart is empty!"));

        
        driver.findElement(By.linkText("Log out")).click();
    }

    
    public void tearDown() {
        driver.quit();
    }
}