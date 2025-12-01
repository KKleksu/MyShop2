package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShippingPage extends PageObject{

    public ShippingPage (WebDriver driver){
        super(driver);

    }

    @FindBy(xpath= "//*[@id='uniform-cgv']")
    WebElement termsCheckBox;

    //@FindBy(xpath = "//*[@id='form']//*[@name='processCarrier']");

    @FindBy(xpath = "//*[@name='processCarrier']")
    WebElement proceedToCheckout;


    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void clickTermsCheckBox() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue("ShippingPage ISN'T VISIBLE",termsCheckBox.isDisplayed());
        termsCheckBox.click();
    }
    public PaymentPage paymentPage(){
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout));
        proceedToCheckout.click();
        return new PaymentPage(driver);
    }

}
