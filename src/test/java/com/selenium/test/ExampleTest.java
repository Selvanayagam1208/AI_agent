package com.selenium.test;

import com.selenium.test.utils.ConfigReader;
import com.selenium.test.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class ExampleTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.createDriver(ConfigReader.getBrowser());
    }

    @Test
    public void testExample() {
        driver.get(ConfigReader.getBaseUrl());
        String title = driver.getTitle();
        assertTrue(title.contains("Example Domain"), "Page title should contain 'Example Domain'");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}