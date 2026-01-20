package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Example test class demonstrating basic Selenium WebDriver usage
 */
public class GoogleSearchTest extends BaseTest {

    // @Test
    public void testGoogleSearch() {
        // Navigate to Google
        driver.get("https://www.google.com");

        // Accept cookies if present (may vary by region)
        try {
            WebElement acceptButton = driver.findElement(By.xpath("//button[contains(text(), 'Accept') or contains(text(), 'I agree')]"));
            acceptButton.click();
        } catch (Exception e) {
            // Cookie banner may not be present
        }

        // Find the search box and enter a query
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.sendKeys(Keys.RETURN);

        // Wait for search results to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("search")));

        // Verify that search results are displayed
        WebElement searchResults = driver.findElement(By.id("search"));
        Assert.assertTrue(searchResults.isDisplayed(), "Search results should be displayed");

        // Verify that the page title contains the search term
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Selenium WebDriver") || pageTitle.contains("Google Search"),
                "Page title should contain search term");
    }

    // @Test
    public void testGoogleHomePage() {
        // Navigate to Google
        driver.get("https://www.google.com");

        // Verify that we're on the Google homepage
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Google"), "Page title should contain 'Google'");

        // Verify that the Google logo is present
        // WebElement logo = driver.findElement(By.cssSelector("img[alt='Google']"));
        // Assert.assertTrue(logo.isDisplayed(), "Google logo should be displayed");
    }
}

