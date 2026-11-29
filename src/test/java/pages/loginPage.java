package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.Driver;

public class loginPage {

    WebElement username = Driver.getDriver().findElement(By.cssSelector("[placeholder=\"Username\"]"));
    WebElement password = Driver.getDriver().findElement(By.cssSelector("[placeholder=\"Password\"]"));
    WebElement loginPage = Driver.getDriver().findElement(By.className("orangehrm-login-layout"));
    WebElement loginBtn = Driver.getDriver().findElement(By.className("oxd-button"));
    WebElement forgotPassword = Driver.getDriver().findElement(By.cssSelector(".orangehrm-login-forgot-header"));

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
}
