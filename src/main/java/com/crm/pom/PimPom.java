package com.crm.pom;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPom {
  
  @FindBy(xpath = "//a[@class='oxd-main-menu-item']/span")
  private WebElement pomClick;
  
  public WebElement pomClick() {
    return pomClick;
  }
  
  @FindBy(xpath = "//div[@class='oxd-topbar-header-title']/span")
  private WebElement pomVisible;
  
  public WebElement pomVisible() {
    return pomVisible;
  }


    @FindBy(xpath = "//a[text()='Menu']")
    private WebElement menu;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement textField;

    @FindBy(xpath = "//div[contains(@class,'oxd-select-text')]")
    private WebElement dropdown;

    @FindBy(xpath = "//span[text()='Option']")
    private WebElement option;

    @FindBy(tagName = "textarea")
    private WebElement textArea;

    @FindBy(xpath = "//button[normalize-space()='Save']")
    private WebElement saveButton;

    // ===== Constructor =====
    public PimPom(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // ===== Getter Methods =====

    public WebElement menu() {
        return menu;
    }

    public WebElement addButton() {
        return addButton;
    }

    public WebElement textField() {
        return textField;
    }

    public WebElement dropdown() {
        return dropdown;
    }

    public WebElement option() {
        return option;
    }

    public WebElement textArea() {
        return textArea;
    }

    public WebElement saveButton() {
        return saveButton;
    }
}