package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class dashBoardPage {


    @FindBy(css = ".oxd-userdropdown-name")
    WebElement userDropdown;

    @FindBy(linkText = "Logout")
    WebElement logoutBtn;

    @FindBy(linkText = "Change Password")
    WebElement changePasswordBtn;

    public dashBoardPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    public void logout() {
        userDropdown.click();
        logoutBtn.click();
    }
}
