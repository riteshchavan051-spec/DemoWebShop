package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage {

WebDriver driver;
WebDriverWait wait;

public RegisterPage(WebDriver driver){
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

By registerLink = By.linkText("Register");
By gender = By.id("gender-male");
By firstName = By.id("FirstName");
By lastName = By.id("LastName");
By email = By.id("Email");
By password = By.id("Password");
By confirmPassword = By.id("ConfirmPassword");
By registerBtn = By.id("register-button");

public void register(){

wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();

wait.until(ExpectedConditions.elementToBeClickable(gender)).click();

driver.findElement(firstName).sendKeys("Ritesh");
driver.findElement(lastName).sendKeys("Chavan");


driver.findElement(email).sendKeys("ritesh@gmail.com");

driver.findElement(password).sendKeys("Test123");
driver.findElement(confirmPassword).sendKeys("Test123");

wait.until(ExpectedConditions.elementToBeClickable(registerBtn)).click();

}

}