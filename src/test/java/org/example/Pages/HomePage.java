package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends PageObject {

    public HomePage(WebDriver driver)
    {
       super(driver);
    }

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));



    public CathegoryPage clickOnCathegoryPage(String catName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='"+catName+"']")));
        driver.findElement(By.xpath("//a[@title='"+catName+"']")).click();

        return new CathegoryPage(driver);
    }



}
