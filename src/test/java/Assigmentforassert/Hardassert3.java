package Assigmentforassert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Hardassert3 {

    @Test
    public void shoppingCartTest() throws InterruptedException {

     
        WebDriver driver = new ChromeDriver();

     
        driver.manage().window().maximize();

      
        driver.get("https://demowebshop.tricentis.com/");

        
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Test@123");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();

        
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Vaishnavi");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("vaish@gmail.com");

        driver.findElement(By.id("add-to-cart-button-2")).click();

        Thread.sleep(2000);

       
        driver.findElement(By.linkText("Shopping cart")).click();


        String productName = driver.findElement(By.className("product-name")).getText();
        Assert.assertTrue(productName.contains("Gift Card"));

        
        driver.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();

        Thread.sleep(2000);


        String message = driver.findElement(By.className("order-summary-content")).getText();
        Assert.assertTrue(message.contains("empty"));

   
        driver.findElement(By.linkText("Log out")).click();

      
        driver.quit();
    }
}