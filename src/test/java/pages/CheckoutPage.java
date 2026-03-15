package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage {

WebDriver driver;
WebDriverWait wait;

public CheckoutPage(WebDriver driver){

this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));

}

By books = By.linkText("Books");
By addToCart = By.xpath("(//input[@value='Add to cart'])[1]");
By cart = By.linkText("Shopping cart");
By terms = By.id("termsofservice");
By checkout = By.id("checkout");

public void checkout(){

wait.until(ExpectedConditions.elementToBeClickable(books)).click();

wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();

wait.until(ExpectedConditions.elementToBeClickable(cart)).click();

wait.until(ExpectedConditions.elementToBeClickable(terms)).click();

wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();

}

}