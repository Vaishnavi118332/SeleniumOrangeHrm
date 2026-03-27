package Pom;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.crm.pom.LeavePagePom;

public class Leavepage extends BaseorangeHrm{
   @Test
   public void leave() {
     
     LeavePagePom leave=new LeavePagePom(driver);
     leave.leaveMenu().click();
     assertTrue(leave.leavePageOpen().isDisplayed(), "Leave Page Is Not Opened");
     System.out.println("Leave Page Is  Opened********************");
     
     leave.assignLeave().click();
   }
}