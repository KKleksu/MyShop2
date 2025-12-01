package org.example.Pages;

import org.example.Tests.HomePageTests;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.SortedMap;

public class CathegoryPage extends PageObject {

    public CathegoryPage(WebDriver driver) {

        super(driver);

    }

    @FindBy(css = ".category-name")
    WebElement findCathegory;

    @FindBy(xpath = "//*[contains(text(),'Printed Summer Dress')]")
    WebElement printedSummerDress;

    @FindBy (css = ".content_scene_cat_bg")
    WebElement cattegoryBanner;

    @FindBy (id = "subcategories")
    WebElement subCategoriesSection;

    @FindBy(css = ".product_list.grid.row")
    WebElement productList;

    @FindBy(id = "categories_block_left")
    WebElement leftCategoriesBlock;
    @FindBy(id= "ul_layered_id_attribute_group_1")
            WebElement leftSizeFilter;
    @FindBy(id = "ul_layered_id_attribute_group_3")
            WebElement leftColorFilter;
    @FindBy(id="ul_layered_id_feature_7")
            WebElement leftPropertiesFilter;
    @FindBy(id="ul_layered_id_feature_5")
    WebElement leftCompositionsFilter;
    @FindBy(id="ul_layered_id_feature_6")
    WebElement leftStylesFilter;
    @FindBy(id="ul_layered_quantity_0")
            WebElement leftAvabilityFilter;
    @FindBy(id="ul_layered_price_0")
            WebElement leftPriceFilter;
    @FindBy(id="informations_block_left_1")
            WebElement leftInformationBlock;
    @FindBy(id="special_block_right")
            WebElement leftSpecialOffer;
    @FindBy(id="stores_block_left")
            WebElement leftOurStores;
    @FindBy(id="layered_category_4")
            WebElement categorieTops;
    @FindBy(css = ".ajax_block_product")
            WebElement topsProducts;





    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void checkOnCathegoryPage(String catName){

        Assert.assertTrue(findCathegory.getText().equals(catName));

    }
    public void goToCathegoryPage (){
        driver.navigate().to("http://www.automationpractice.pl/index.php?id_category=3&controller=category");
    }

    public ProductPage clickProduct(){
        printedSummerDress.click();
        return new ProductPage(driver);


    }
    public void checkVisibilityOnCategoryPage(){
        wait.until(ExpectedConditions.visibilityOf(cattegoryBanner));
        Assert.assertTrue("Banner non visible",cattegoryBanner.isDisplayed());
        Assert.assertTrue("SubCattegories non visible",subCategoriesSection.isDisplayed());
        Assert.assertTrue("Product list non visible",productList.isDisplayed());
        Assert.assertTrue("LeftCategoryBlock non Visible", leftCategoriesBlock.isDisplayed());
        Assert.assertTrue("Left size filter non visible", leftSizeFilter.isDisplayed());
        Assert.assertTrue("Left Color filter non visible", leftColorFilter.isDisplayed());
        Assert.assertTrue("Left properties filter non visible", leftPropertiesFilter.isDisplayed());
        Assert.assertTrue("Left compositions filter non visible", leftCompositionsFilter.isDisplayed());
        Assert.assertTrue("Left styles filter non visible",leftStylesFilter.isDisplayed());
        Assert.assertTrue("Left avability filter non visivle", leftAvabilityFilter.isDisplayed());
        Assert.assertTrue("Left price filter non visible", leftPriceFilter.isDisplayed());
        Assert.assertTrue("Left information block non visible", leftInformationBlock.isDisplayed());
        Assert.assertTrue("Left special offer non visible", leftSpecialOffer.isDisplayed());
        Assert.assertTrue("Left our stores non visible", leftOurStores.isDisplayed());
    }
    public void countTopsProducts() throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(cattegoryBanner));
        categorieTops.click();
        Thread.sleep(1000);
        List<WebElement> topSection = driver.findElements(By.cssSelector(".ajax_block_product"));
        int topSectionCount = topSection.size();
        System.out.println(topSectionCount);
        Assert.assertTrue(topSectionCount==2);
    }


}
