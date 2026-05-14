package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    By loginButton = By.xpath("//button[contains(text(),'Login')]");

    By customerLogin =
            By.xpath("//h2[contains(text(),'Customer Login')]");

    By registerText =
            By.xpath("//button[contains(text(),'Register')]");

    By fullName = By.xpath("//input[@placeholder='Full Name']");

    By email = By.xpath("//input[@placeholder='Email Address']");

    By phone = By.xpath("//input[contains(@placeholder,'Phone')]");

    By password = By.xpath("//input[@placeholder='Password']");

    By createAccount =
            By.xpath("//button[contains(text(),'Create Account')]");


    public WebElement waitForElement(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public void clickLoginButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void clickCustomerLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(customerLogin)).click();
    }

    public void clickRegisterText() {

        wait.until(
                ExpectedConditions.elementToBeClickable(registerText)).click();
    }

    public void clickCreateAccount() {

        wait.until(
                ExpectedConditions.elementToBeClickable(createAccount)).click();
    }


    public void enterFullName(String name) {

        waitForElement(fullName).sendKeys(name);
    }

    public void enterEmail(String mail) {

        waitForElement(email).sendKeys(mail);
    }

    public void enterPhone(String mobile) {

        waitForElement(phone).sendKeys(mobile);
    }

    public void enterPassword(String pass) {

        waitForElement(password).sendKeys(pass);
    }
}