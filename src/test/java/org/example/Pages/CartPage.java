package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends PageObject{

    public CartPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "(//a[@title='Proceed to checkout'])[2]")
    WebElement proceedToCheckout;

    public AuthenticationPage authenticationPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout));
        Assert.assertTrue("Cart page ISN'T visible",proceedToCheckout.isDisplayed());
        proceedToCheckout.click();
        return new AuthenticationPage(driver);

    }
}
