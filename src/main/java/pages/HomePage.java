
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".btn_inventory")
    private WebElement firstProductAddToCart;

    @FindBy(id = "shopping_cart_container")
    private WebElement cartIcon;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void handlePopupIfPresent() {
        try {
            WebElement popup = wait.until(ExpectedConditions
                .elementToBeClickable(By.cssSelector(".btn_secondary")));
            popup.click();
            System.out.println("Popup closed!");
        } catch (Exception e) {
            System.out.println("No popup found, continuing...");
        }
    }

    public void addFirstProductToCart() {
        handlePopupIfPresent();
        firstProductAddToCart.click();
    }

    public void goToCart() {
        cartIcon.click();
    }
}
