package com.crm.pom;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePagePom {

    // Leave Menu
    @FindBy(xpath = "//a[.='Leave']")
    private WebElement leaveMenu;
    
    @FindBy(xpath = "//div[@class='oxd-topbar-header-title']//span")
    private WebElement leavePageOpen;

    // Assign Leave
    @FindBy(xpath = "//a[.='Assign Leave']")
    private WebElement assignLeave;

    // Employee Name (Type for hints...)
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    // Leave Type Dropdown
    @FindBy(xpath = "//div[contains(@class,'oxd-select-text')]")
    private WebElement leaveTypeDropdown;

    // Select Leave Type (CAN - Bereavement)
    @FindBy(xpath = "//span[.='CAN - Bereavement']")
    private WebElement leaveTypeOption;

    // From Date
    @FindBy(xpath = "(//input[contains(@class,'oxd-input')])[2]")
    private WebElement fromDate;

    // To Date
    @FindBy(xpath = "(//input[contains(@class,'oxd-input')])[3]")
    private WebElement toDate;

    // Comment TextArea
    @FindBy(tagName = "textarea")
    private WebElement comment;

    // Assign Button
    @FindBy(xpath = "//button[normalize-space()='Assign']")
    private WebElement assignButton;

    // Partial Days Dropdown (-- Select --)
    @FindBy(xpath = "//div[text()='-- Select --']")
    private WebElement partialDaysDropdown;

    // All Days Option
    @FindBy(xpath = "//span[.='All Days']")
    private WebElement allDays;

    // Duration Dropdown (-- Select --)
    @FindBy(xpath = "//div[text()='-- Select --']")
    private WebElement durationDropdown;

    // Half Day - Morning
    @FindBy(xpath = "//div[.='Half Day - Morning']")
    private WebElement halfDayMorning;

    // OK Button
    @FindBy(xpath = "//button[normalize-space()='Ok']")
    private WebElement okButton;

    // Constructor
    public LeavePagePom(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // ===== Getter Methods =====

    public WebElement leaveMenu() {
        return leaveMenu;
    }
    
    public WebElement leavePageOpen() {
        return leavePageOpen;
    }

    public WebElement assignLeave() {
        return assignLeave;
    }

    public WebElement employeeName() {
        return employeeName;
    }

    public WebElement leaveTypeDropdown() {
        return leaveTypeDropdown;
    }

    public WebElement leaveTypeOption() {
        return leaveTypeOption;
    }

    public WebElement fromDate() {
        return fromDate;
    }

    public WebElement toDate() {
        return toDate;
    }

    public WebElement comment() {
        return comment;
    }

    public WebElement assignButton() {
        return assignButton;
    }

    public WebElement partialDaysDropdown() {
        return partialDaysDropdown;
    }

    public WebElement allDays() {
        return allDays;
    }

    public WebElement durationDropdown() {
        return durationDropdown;
    }

    public WebElement halfDayMorning() {
        return halfDayMorning;
    }

    public WebElement okButton() {
        return okButton;
    }
}