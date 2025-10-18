package com.selenium.test;

import com.selenium.test.pages.LoginPage;
import com.selenium.test.pages.ProductPage;
import com.selenium.test.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import static org.testng.Assert.*;

public class ShoppingTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.createDriver("chrome");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
    }

    @Test
    public void testAddProductToCart() {
        // Navigate to the login page
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        
        // Login with credentials
        loginPage.login("rahulshettyacademy", "learning");
        
        // Add iPhone X to cart
        productPage.addProductToCart("iphone X");
        
        // Go to checkout
        productPage.goToCheckout();
        
        // Verify product is in cart
        assertTrue(productPage.isProductInCart("iphone X"), 
                  "iPhone X should be present in the cart");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}