package org.example.Pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AuthenticationPage extends PageObject{

    public AuthenticationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "SubmitCreate")
    WebElement createAnAccountButton;

    @FindBy(id = "email_create")
    WebElement emailAdressText;

    @FindBy(id="id_gender1")
    WebElement pickGenderMan;

    @FindBy(id = "customer_firstname")
    WebElement firstNameText;

    @FindBy(id = "customer_lastname")
    WebElement lastNameText;

    @FindBy(id = "passwd")
    WebElement passwordText;

    @FindBy(id="newsletter")
    WebElement newsLetter;

    @FindBy(id = "submitAccount")
    WebElement registerButton;

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

public void putInMail(String mail){

    wait.until(ExpectedConditions.visibilityOf(emailAdressText));
    Assert.assertTrue("Authentication page ISN'T visible",emailAdressText.isDisplayed());
    emailAdressText.sendKeys(mail);
}

public void clickCreateAccount(){

    wait.until(ExpectedConditions.elementToBeClickable(createAnAccountButton));
    createAnAccountButton.click();
}

public void chooseGenderMan(){
    wait.until(ExpectedConditions.visibilityOf(pickGenderMan));
    pickGenderMan.click();
}
public void fillFirstName(String FirstName){
    wait.until(ExpectedConditions.visibilityOf(firstNameText));
    firstNameText.sendKeys(FirstName);
}
public void fillLastName(String LastName){
    wait.until(ExpectedConditions.visibilityOf(lastNameText));
    lastNameText.sendKeys(LastName);
}
public void fillPassword(String Password){
    wait.until(ExpectedConditions.visibilityOf(passwordText));
    passwordText.sendKeys(Password);
}
public void dateOfBirth(String day, String month, String year){
    wait.until(ExpectedConditions.visibilityOf(registerButton));
    driver.findElement(By.xpath("//*[@id='days']/*[@value='"+day+"']")).click();
    driver.findElement(By.xpath("//*[@id='months']/*[@value='"+month+"']")).click();
    driver.findElement(By.xpath("//*[@id='years']/*[@value='"+year+"']")).click();
}
public void clickNewsLetter(){

    newsLetter.click();
}
public AddressPage addressPage(){
    registerButton.click();
    return new AddressPage(driver);
}

}
