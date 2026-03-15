package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {

WebDriver driver;
WebDriverWait wait;

public LoginPage(WebDriver driver){
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

By loginLink = By.linkText("Log in");
By email = By.id("Email");
By password = By.id("Password");
By loginBtn = By.xpath("//input[@value='Log in']");

public void login(){

wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();

wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys("ritesh@gmail.com");

driver.findElement(password).sendKeys("Test123");

wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

}

}