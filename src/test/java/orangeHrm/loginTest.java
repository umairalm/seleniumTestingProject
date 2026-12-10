package orangeHrm;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import pages.dashBoardPage;
import pages.loginPage;
import utilities.Driver;

public class loginTest {

    @Test
    public void userLoginLogout() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Admin", "admin123");

        assertTrue(loginPage.dashBoardPageDisplayed());

        dashBoardPage.logout();

        assertTrue(loginPage.loginPageDisplayed());

    }

    @Test
    public void wrongPasswordLogin() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Admin", "adminAdmin");

        assertTrue(loginPage.invalidCredDisplayed());

        assertTrue(loginPage.loginPageDisplayed());

    }

    @Test
    public void wrongUsernameLogin() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Administration", "admin123");

        assertTrue(loginPage.invalidCredDisplayed());

        assertTrue(loginPage.loginPageDisplayed());

    }

    @Test
    public void emptyUsernameShowsRequiredMessage() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("", "admin123");

        assertTrue(page.userNameRequiredText());
        assertTrue(page.loginPageDisplayed());
    }

    @Test
    public void emptyPasswordShowsRequiredMessage() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("Admin", "");

        assertTrue(page.passwordRequiredText());
        assertTrue(page.loginPageDisplayed());
    }

    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
