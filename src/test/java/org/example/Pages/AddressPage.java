package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddressPage extends PageObject{

    public AddressPage (WebDriver driver){
        super(driver);
    }

    @FindBy(id = "company")
    WebElement companyText;
    @FindBy(id = "address1")
    WebElement adressText1;
    @FindBy(id = "address2")
    WebElement adressText2;
    @FindBy(id = "city")
    WebElement cityText;
    @FindBy(id = "postcode")
    WebElement postCodeText;
    @FindBy(id="phone")
    WebElement phoneText;
    @FindBy(id="phone_mobile")
    WebElement mobilePhoneText;
    @FindBy(id = "other")
    WebElement otherText;
    @FindBy(id = "submitAddress")
    WebElement submitAddressButton;
    @FindBy(css = "button.button.btn")
    WebElement proceedToCheckout;
    @FindBy(id = "alias")
    WebElement aliasText;

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void fillCompanyName(String companyName){
        wait.until(ExpectedConditions.visibilityOf(companyText));
        Assert.assertTrue("Addres page ISN'T visible",companyText.isDisplayed());
    companyText.sendKeys(companyName);
    }
    public void fillAdressText1(String adress1){
        wait.until(ExpectedConditions.visibilityOf(adressText1));
        adressText1.sendKeys(adress1);
    }
    public void fillAdressText2(String adress2){
        wait.until(ExpectedConditions.visibilityOf(adressText2));
        adressText2.sendKeys(adress2);
    }
    public void fillCityText(String city){
        wait.until(ExpectedConditions.visibilityOf(cityText));
        cityText.sendKeys(city);
    }
    public void clickState(String state){
        wait.until(ExpectedConditions.visibilityOf(aliasText));
        //driver.findElement(By.id("id_state")).click();
        driver.findElement(By.xpath("//*[@id='id_state']/option[contains(text(),'"+state+"')]")).click();
    }
    public void fillPostCode(String postCode){
        wait.until(ExpectedConditions.visibilityOf(postCodeText));
        postCodeText.sendKeys(postCode);
    }
    public void fillPhone(String phone){
        wait.until(ExpectedConditions.visibilityOf(phoneText));
        phoneText.sendKeys(phone);
    }
    public void fillMobilePhone(String mobilePhone){
        wait.until(ExpectedConditions.visibilityOf(mobilePhoneText));
        mobilePhoneText.sendKeys(mobilePhone);
    }
    public void fillOtherText (String additionalText){
        wait.until(ExpectedConditions.visibilityOf(otherText));
        otherText.sendKeys(additionalText);
    }
    public void fillAliasText(String alias){
        wait.until(ExpectedConditions.visibilityOf(aliasText));
        aliasText.sendKeys(alias);
    }
    public void clickSubmitAddressButton(){
        wait.until(ExpectedConditions.visibilityOf(submitAddressButton));
        submitAddressButton.click();
    }
    public ShippingPage shippingPage(){
        wait.until(ExpectedConditions.visibilityOf(proceedToCheckout));
        proceedToCheckout.click();
        return new ShippingPage(driver);
    }
}


