package org.example.Tests;

import org.example.Pages.CathegoryPage;
import org.example.Pages.HomePage;
import org.example.Pages.ProductPage;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class HomePageTests extends Setup {

    @Test
    public void test1(){

        HomePage homePage = new HomePage(driver);
        homePage.clickOnCathegoryPage("Women");
        CathegoryPage cathegoryPage = new CathegoryPage(driver);
        cathegoryPage.checkOnCathegoryPage("Women");

        cathegoryPage.clickProduct();
        //ProductPage productPage = new ProductPage(driver);

    }
}
