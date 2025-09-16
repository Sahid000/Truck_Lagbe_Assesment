package com.example.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
    private AppiumDriver<MobileElement> driver;
    private WebDriverWait wait;

    public LoginPage(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 20);
    }

    private By phoneField = By.className("android.widget.EditText");
    private By sendOtpBtn = By.xpath("//*[@text='Send OTP' or @text='পাঠান']");
    private By otpField = By.className("android.widget.EditText");

    public void enterPhone(String phone) {
        wait.until(ExpectedConditions.presenceOfElementLocated(phoneField)).sendKeys(phone);
    }

    public void clickSendOtp() {
        driver.findElement(sendOtpBtn).click();
    }

    public void enterOtp(String otp) {
        wait.until(ExpectedConditions.presenceOfElementLocated(otpField)).sendKeys(otp);
    }
}

