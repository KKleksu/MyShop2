package org.example.Tests;


import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Setup {

    public static WebDriver driver = null;
    public String testName;

    @Before
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.automationpractice.pl/index.php");
    }
    @After
    public void setDown(){
        Setup.driver.quit();
    }
}


