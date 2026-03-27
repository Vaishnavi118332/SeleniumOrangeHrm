package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin  {
@FindBy(xpath = "//span[text()='Admin']")
private WebElement admin;

@FindBy(xpath = "//h6[text()='User Management']")
private WebElement userMangement;

@FindBy(xpath="//button[text()=' Add ']")
private WebElement add;

@FindBy(xpath = "//div[@class='oxd-select-text oxd-select-text--active']")
private WebElement user_role;

@FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
private WebElement dropDownAdmin;

@FindBy(xpath = "//div[@role='option']//span[text()='Admin']")
private WebElement selectAdmin;

@FindBy(xpath = "//input[@placeholder='Type for hints...']")
private WebElement employeeName;

@FindBy (xpath = "(//div[@class='oxd-select-text-input'])[2]")
private WebElement status;


@FindBy(xpath = "//label[text()='Username']")
private WebElement usernameField;
@FindBy(xpath = "//div[@class='oxd-topbar-header-title']/span")
private WebElement headerTitle;




@FindBy(xpath = "//label[text()='Password']/following::input[@type='password'][1]")
private WebElement password;

@FindBy(xpath = "//label[text()='Confirm Password']/following::input[@type='password'][1]")
private WebElement confirmPassword;

public Admin(WebDriver driver) {
  PageFactory.initElements(driver,this);
}
public WebElement headerTitle() {
  return headerTitle;
}
public WebElement admin() {
  return admin;
}

public WebElement userMangement() {
  return userMangement;
}
 

public WebElement usernameField() {
  return usernameField;
}
 public WebElement status() {
    return status;
  }
 
 public WebElement employeeName() {
    return employeeName;
  }
 
 public WebElement dropDownAdmin() {
   return dropDownAdmin;
 }
 
 public WebElement user_role() {
   return user_role;
 }
 
 public WebElement add() {
   return add;
 }
 public WebElement selectAdmin() {
   return selectAdmin;
 }
 public WebElement confirmPassword() {
   return confirmPassword;
 }
 public WebElement password() {
   return password;
 }
 



}