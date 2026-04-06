package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;

public class SauceDemoTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);
    }

    // =================== POSITIVE TESTS ===================

    @Test(priority = 1)
    public void testLogin() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.handlePopupIfPresent();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
            "Login failed!");
    }

    @Test(priority = 2)
    public void testAddToCart() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.handlePopupIfPresent();
        homePage.addFirstProductToCart();
        homePage.goToCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"),
            "Cart page not loaded!");
    }

    @Test(priority = 3)
    public void testCheckout() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.handlePopupIfPresent();
        homePage.addFirstProductToCart();
        homePage.goToCart();
        cartPage.clickCheckout();
        cartPage.fillCheckoutInfo("John", "Doe", "12345");
        cartPage.clickFinish();
        Assert.assertEquals(cartPage.getOrderConfirmationText(),
            "Thank you for your order!",
            "Order not confirmed!");
    }

    // =================== NEGATIVE TESTS ===================

    @Test(priority = 4)
    public void testInvalidLogin() {
        loginPage.login("invalid_user", "wrong_password");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),
            "Should stay on login page!");
    }

    @Test(priority = 5)
    public void testEmptyUsername() {
        loginPage.login("", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
            "Error message not shown!");
    }

    @Test(priority = 6)
    public void testEmptyPassword() {
        loginPage.login("standard_user", "");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"),
            "Error message not shown!");
    }

    @Test(priority = 7)
    public void testLockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
            "Locked out error not shown!");
    }

    // =================== TEARDOWN ===================

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}