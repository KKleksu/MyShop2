package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderConfirmationPage extends PageObject{
    public OrderConfirmationPage(WebDriver driver){
        super(driver);

    }
    @FindBy(css = "p.alert.alert-success")
    WebElement successAlert;

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void orderConfirmation(){
    wait.until(ExpectedConditions.visibilityOf(successAlert));
        Assert.assertTrue(successAlert.isDisplayed());

    }

}
