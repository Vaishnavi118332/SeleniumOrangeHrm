package Assigmentforassert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class Hardassert2 {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        
        driver = new ChromeDriver();

        
        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void verifyRemoveHighestPriceProduct() {

        
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        
        driver.findElement(By.linkText("Digital downloads")).click();

        
        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));
        for (WebElement btn : addToCartButtons) {
            btn.click();
        }

        
        driver.findElement(By.linkText("Shopping cart")).click();

        
        List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

        double maxPrice = 0;
        int maxIndex = 0;

        
        for (int i = 0; i < prices.size(); i++) {
            String priceText = prices.get(i).getText().replace("$", "").trim();
            double price = Double.parseDouble(priceText);

            if (price > maxPrice) {
                maxPrice = price;
                maxIndex = i;
            }
        }

        
        List<WebElement> removeCheckbox = driver.findElements(By.name("removefromcart"));
        removeCheckbox.get(maxIndex).click();

        driver.findElement(By.name("updatecart")).click();

     
        List<WebElement> updatedPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

        boolean isRemoved = true;

        for (WebElement price : updatedPrices) {
            if (price.getText().contains(String.valueOf(maxPrice))) {
                isRemoved = false;
                break;
            }
        }

        Assert.assertTrue(isRemoved, "Highest price product NOT removed");

    
        driver.findElement(By.linkText("Log out")).click();

        
        Assert.assertTrue(driver.findElement(By.linkText("Log in")).isDisplayed(),
                "Logout failed");
    }

    
    public void tearDown() {
        // Close browser
        driver.quit();
    }
}