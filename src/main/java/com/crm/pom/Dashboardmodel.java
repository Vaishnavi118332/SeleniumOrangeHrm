package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboardmodel {

  @FindBy(xpath = "//span[text() ='Dashboard']")
  private WebElement dashboard_Btn;
  
  @FindBy(xpath = "//div[@title='Assign Leave']")
  private WebElement assignLeave_btn;
  
  @FindBy(xpath = "//div[@title='Leave List']")
  private WebElement leaveList_btn;
  
  public Dashboardmodel(WebDriver driver) {
       PageFactory.initElements(driver, this);
  }
  
  public WebElement getDashboard() {
    return dashboard_Btn;
  }
  
  public WebElement getAssignLeave() {
    return assignLeave_btn;
  }
  
  public WebElement getLeaveList() {
    return leaveList_btn;
  }
  
}