package org.example.Tests;

import org.example.Pages.CathegoryPage;
import org.example.Pages.HomePage;
import org.junit.Test;

public class CategoryPageTests extends Setup{

    @Test
    public void checkElementsOnCategoryPage(){
        HomePage homePage = new HomePage(driver);
        homePage.clickOnCathegoryPage("Women");
        CathegoryPage cathegoryPage = new CathegoryPage(driver);
        cathegoryPage.checkVisibilityOnCategoryPage();
    }
    @Test
    public void checkFilter() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        homePage.clickOnCathegoryPage("Women");
        CathegoryPage cathegoryPage = new CathegoryPage(driver);
        cathegoryPage.countTopsProducts();
    }
}
