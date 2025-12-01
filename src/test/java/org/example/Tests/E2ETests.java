package org.example.Tests;

import org.example.Pages.*;
import org.junit.Test;
import org.mockito.internal.matchers.Or;

public class E2ETests extends Setup{


    @Test
    public void buyItemFromCathegory() throws InterruptedException {

        HomePage homePage = new HomePage(driver);
        homePage.clickOnCathegoryPage("Women");
        CathegoryPage cathegoryPage = new CathegoryPage(driver);
        cathegoryPage.checkOnCathegoryPage("Women");
        cathegoryPage.clickProduct();
        ProductPage productPage = new ProductPage(driver);
        productPage.chooseSizeM();
        productPage.chooseColor();
        productPage.clickAddToCart();
        productPage.cartPage();
        CartPage cartPage = new CartPage(driver);
        cartPage.authenticationPage();
        AuthenticationPage authenticationPage = new AuthenticationPage(driver);
        authenticationPage.putInMail("adamaxdazzczzaadqay@mail.com");
        authenticationPage.clickCreateAccount();
        authenticationPage.chooseGenderMan();
        authenticationPage.fillFirstName("Adam");
        authenticationPage.fillLastName("Burak");
        authenticationPage.fillPassword("A1AS56W232dsagfd");
        authenticationPage.dateOfBirth("2","5","1995");
        authenticationPage.clickNewsLetter();
        authenticationPage.addressPage();
        AddressPage addressPage = new AddressPage(driver);
        addressPage.fillCompanyName("KUPA");
        addressPage.fillAdressText1(" UL. Kurkowa 22/48");
        addressPage.fillAdressText2("Wrocław");
        addressPage.fillCityText("Wrocław");
        addressPage.clickState("Alaska");
        addressPage.fillPostCode("55555");
        addressPage.fillPhone("123456798");
        addressPage.fillMobilePhone("321654987");
        addressPage.fillOtherText("a by coś było");
        addressPage.fillAliasText("Nowy adres2");
        addressPage.clickSubmitAddressButton();
        addressPage.shippingPage();
        ShippingPage shippingPage = new ShippingPage(driver);
        shippingPage.clickTermsCheckBox();
        shippingPage.paymentPage();
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.clickBankWireButton();
        paymentPage.orderConfirmationPage();
        OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage(driver);
        orderConfirmationPage.orderConfirmation();
    }


}
