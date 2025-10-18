package com.selenium.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductPage extends BasePage {
    // Locators
    private final By productCards = By.cssSelector(".card");
    private final By productTitles = By.cssSelector(".card h4 a");
    private final By addToCartButtons = By.cssSelector(".card-footer .btn-info");
    private final By checkoutButton = By.cssSelector("a[class*='btn-primary']");
    private final By cartProductNames = By.cssSelector("tr td:nth-child(1)");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addProductToCart(String productName) {
        wait.until(ExpectedConditions.presenceOfElementLocated(productTitles));
        List<WebElement> titles = driver.findElements(productTitles);
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).getText().trim().equalsIgnoreCase(productName)) {
                wait.until(ExpectedConditions.elementToBeClickable(buttons.get(i))).click();
                break;
            }
        }
        // Wait for success message or any indication that product was added
        try {
            Thread.sleep(1000); // Small wait for animation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void goToCheckout() {
        click(checkoutButton);
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> products = driver.findElements(cartProductNames);
        return products.stream()
                .anyMatch(product -> product.getText().trim().equalsIgnoreCase(productName));
    }
}