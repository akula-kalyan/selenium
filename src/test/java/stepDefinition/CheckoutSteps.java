package stepDefinition; // matches your folder structure
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.*;

import java.time.Duration;

public class CheckoutSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("the user is on the Sauce Demo login page")
    public void user_on_login_page() {
        // Initialize WebDriver
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Initialize explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until username field is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
    }

    @When("the user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("clicks the login button")
    public void clicks_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("the user should be redirected to the inventory page")
    public void user_redirected_to_inventory() {
        // Wait until inventory page is loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        // Verify URL contains "inventory.html"
        assertTrue(driver.getCurrentUrl().contains("inventory.html"));

        // Verify product list is displayed
        assertTrue(driver.findElement(By.className("inventory_list")).isDisplayed());

        driver.quit();
    }

    @Then("an error message {string} should be displayed")
    public void error_message_displayed(String expectedMessage) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
        String actualMessage = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertEquals(expectedMessage, actualMessage);
        driver.quit();
    }
}
