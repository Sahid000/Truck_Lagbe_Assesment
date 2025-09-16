package com.example.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CreateTripPage {
    private AppiumDriver<MobileElement> driver;
    private WebDriverWait wait;

    public CreateTripPage(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 20);
    }

    private By createTripBtn = By.xpath("//*[@text='Create Trip' or @text='ট্রিপ তৈরি করুন']");
    private By pickupField = By.xpath("//android.widget.EditText[1]");
    private By dropField = By.xpath("//android.widget.EditText[2]");
    private By descriptionField = By.className("android.widget.EditText");
    private By submitBtn = By.xpath("//*[@text='Post Trip' or @text='ট্রিপ পোস্ট']");

    public void startCreateTrip() {
        wait.until(ExpectedConditions.presenceOfElementLocated(createTripBtn)).click();
    }

    public void setPickup(String pickup) {
        driver.findElement(pickupField).sendKeys(pickup);
    }

    public void setDrop(String drop) {
        driver.findElement(dropField).sendKeys(drop);
    }

    public void setDescription(String desc) {
        driver.findElement(descriptionField).sendKeys(desc);
    }

    public void submitTrip() {
        driver.findElement(submitBtn).click();
    }
}
