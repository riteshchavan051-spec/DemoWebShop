package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage {

WebDriver driver;
WebDriverWait wait;

public ProductPage(WebDriver driver){
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

By books = By.linkText("Books");
By addToCart = By.xpath("(//input[@value='Add to cart'])[1]");

public void addProduct(){

wait.until(ExpectedConditions.elementToBeClickable(books)).click();

wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();

}

}