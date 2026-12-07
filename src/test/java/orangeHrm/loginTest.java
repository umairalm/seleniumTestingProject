package orangeHrm;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.dashBoardPage;
import pages.loginPage;
import utilities.Driver;

public class loginTest {

    @Tag("tc-01")
    @Test
    public void userLoginLogout() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Admin", "admin123");

        assertTrue(loginPage.dashBoardPageDisplayed());

        dashBoardPage.logout();

        assertTrue(loginPage.loginPageDisplayed());

        Driver.closeDriver();
    }

    @Tag("tc-02")
    @Test
    public void wrongUsernameLogin() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Administration", "admin123");

        assertTrue(loginPage.invalidCredDisplayed());

        assertTrue(loginPage.loginPageDisplayed());

        Driver.closeDriver();
    }

    @Tag("tc-03")
    @Test
    public void wrongPasswordLogin() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Admin", "adminAdmin");

        assertTrue(loginPage.invalidCredDisplayed());

        assertTrue(loginPage.loginPageDisplayed());

        Driver.closeDriver();
    }

    @Tag("tc-04")
    @Test
    public void userNameMissing() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        loginPage.login("", "admin123");

        assertTrue(loginPage.userNameRequiredText());

        assertFalse(loginPage.passwordRequiredText());

        assertTrue(loginPage.loginPageDisplayed());

        Driver.closeDriver();
    }

    @Tag("tc-05")
    @Test
    public void passwordMissing() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        loginPage.login("Admin", "");

        assertFalse(loginPage.userNameRequiredText());

        assertTrue(loginPage.passwordRequiredText());

        assertTrue(loginPage.loginPageDisplayed());

        Driver.closeDriver();
    }
}
