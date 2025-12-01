package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends PageObject{

    public ProductPage (WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//*[@id='group_1']//*[@title='M']")
    WebElement sizeSelectM;

    @FindBy(id= "color_14")
    WebElement selectColorBlue;

    @FindBy(id = "add_to_cart")
    WebElement addToCart;

    @FindBy(xpath = "//*[@title='Proceed to checkout']")
    WebElement proceedToCheckout;

public void chooseSizeM() throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.elementToBeClickable(sizeSelectM));
    Thread.sleep(1000);
    Assert.assertTrue("Product page ISN'T visible",sizeSelectM.isDisplayed());
    sizeSelectM.click();
    }
public void chooseColor() throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
    wait.until(ExpectedConditions.elementToBeClickable(selectColorBlue));
    Thread.sleep(1000);
    selectColorBlue.click();
}
public void clickAddToCart(){
    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));

    addToCart.click();
}
public CartPage cartPage(){
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout));
    proceedToCheckout.click();
    return new CartPage(driver);

}
}
