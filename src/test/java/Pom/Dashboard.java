package Pom;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.pom.Dashboardmodel;



public class Dashboard  extends BaseorangeHrm{
  
  
  @Test
  public void dashBoard() {
    
   Dashboardmodel dash = new Dashboardmodel(driver);
   
   dash.getDashboard().click();
   
    WebElement assignLeave = dash.getAssignLeave();
    if(assignLeave.isEnabled()) {
      System.out.println("Assign Leave is clickable");
    }else {
      System.out.println("Assign leave btn is not clickable");
    }
  }
  

}