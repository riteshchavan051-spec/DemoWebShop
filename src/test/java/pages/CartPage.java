package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage {

WebDriver driver;
WebDriverWait wait;

public CartPage(WebDriver driver){
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

By cart = By.linkText("Shopping cart");

public void openCart(){

wait.until(ExpectedConditions.elementToBeClickable(cart)).click();

}

}