package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class loginPage {


    @FindBy(css = "[placeholder=\"Username\"]")
    WebElement username;

    @FindBy(css = "[placeholder=\"Password\"]")
    WebElement password;

    @FindBy(className = "orangehrm-login-layout")
    WebElement loginPage;

    @FindBy(className = "oxd-button")
    WebElement loginBtn;

    @FindBy(css = ".orangehrm-login-forgot-header")
    WebElement forgotPassword;

    @FindBy(css = ".oxd-alert-content-text")
    WebElement invalidCredText;

    @FindBy(xpath = "//input[@name='username']/parent::div/following-sibling::span[1]")
    WebElement userNameRequired;

    @FindBy(xpath = "//input[@name='password']/parent::div/following-sibling::span[1]")
    WebElement passwordRequired;

    public loginPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    public void login(String name, String userPassword) {
        username.click();
        username.sendKeys(name);
        password.click();
        password.sendKeys(userPassword);
        loginBtn.click();
    }

    public WebElement dashboardPage() {
        return Driver.getDriver().findElement(By.cssSelector(".orangehrm-dashboard-grid"));
    }

    public boolean dashBoardPageDisplayed() {
        return dashboardPage().isDisplayed();
    }

    public boolean loginPageDisplayed() {
        return loginPage.isDisplayed();
    }

    public boolean invalidCredDisplayed() {
        return invalidCredText.isDisplayed();
    }

    public boolean userNameRequiredText() {
        try {
            return userNameRequired.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean passwordRequiredText() {
        try {
            return passwordRequired.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
