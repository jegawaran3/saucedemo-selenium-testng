package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;
import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(listeners.ExtentReportListener.class)
public class SauceDemoTest {
    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;
    CartPage cartPage;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1)
    public void validLoginTest() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Login failed!");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        loginPage.login("wrong_user", "wrong_pass");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"), "Error not shown!");
    }

    @Test(priority = 3)
    public void lockedUserLoginTest() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), "Locked error not shown!");
    }

    @Test(priority = 4)
    public void addToCartTest() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.addFirstProductToCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Cart add failed!");
    }

    @Test(priority = 5)
    public void goToCartTest() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.addFirstProductToCart();
        homePage.goToCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not opened!");
    }

    @Test(priority = 6)
    public void checkoutTest() {
        loginPage.login("standard_user", "secret_sauce");
        homePage.addFirstProductToCart();
        homePage.goToCart();
        cartPage.clickCheckout();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Checkout failed!");
    }

    @Test(priority = 7)
    public void emptyUsernameTest() {
        loginPage.login("", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), "Error not shown!");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}