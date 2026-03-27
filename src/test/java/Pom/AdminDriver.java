package Pom;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.crm.pom.Admin;


public class AdminDriver extends BaseorangeHrm {
  @Test
public void admin() {
    
    Admin admin=new Admin(driver);
    admin.admin().click();
    assertTrue(admin.headerTitle().isDisplayed(),"Admin page is not Opened");
         System.out.println("Admin page is  Opened");
    admin.add().click();
    admin.dropDownAdmin().click();
    
  
}
}