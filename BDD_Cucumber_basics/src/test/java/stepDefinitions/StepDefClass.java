package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.After;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.testng.Assert;

public class StepDefClass {

    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on the OrangeHRM login page")
    public void user_is_on_login_page() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        driver.get(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );
    }

    @When("User enters valid username")
    public void user_enters_valid_username() {

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        );

        username.sendKeys("Admin");
    }

    @When("User enters valid password")
    public void user_enters_valid_password() {

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("password")
                )
        );

        password.sendKeys("admin123");
    }

    @When("User clicks on the login button")
    public void user_clicks_login_button() {

        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        );

        loginButton.click();
    }

    @Then("User should successfully login to OrangeHRM")
    public void user_should_successfully_login() {

        WebElement dashboard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[text()='Dashboard']")
                )
        );

        Assert.assertTrue(
                dashboard.isDisplayed(),
                "Dashboard is not displayed!"
        );

        System.out.println("Login successful!");
        System.out.println("OrangeHRM Dashboard displayed.");
    }

    @After
    public void tearDown() {

        if (driver != null) {
            //driver.quit();
        }
    }
}