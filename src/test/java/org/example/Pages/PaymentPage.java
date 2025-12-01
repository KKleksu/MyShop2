package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage extends PageObject{
    public PaymentPage (WebDriver driver){
        super(driver);

    }
    @FindBy(css = ".bankwire")
    WebElement bankWireButton;
    @FindBy(css = "button.button")
    WebElement confirmOrderButton;

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void clickBankWireButton(){
        wait.until(ExpectedConditions.elementToBeClickable(bankWireButton));
        Assert.assertTrue("PaymentPage ISN'T visible",bankWireButton.isDisplayed());
        bankWireButton.click();
    }
    public OrderConfirmationPage orderConfirmationPage(){
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        confirmOrderButton.click();
        return new OrderConfirmationPage(driver);

    }
}
