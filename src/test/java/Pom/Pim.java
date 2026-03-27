package Pom;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.crm.pom.PimPom;

public class Pim extends BaseorangeHrm{
  @Test
public void pim() {
  
    PimPom pim=new PimPom(driver);
    pim.pomClick().click();
    assertTrue(pim.pomVisible().isDisplayed(),"Pim page not Opened");
    System.out.println("Pim page is opened");
  
}
}