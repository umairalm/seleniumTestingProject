package orangeHrm;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.dashBoardPage;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

public class loginTest {

    @Tag("tc-01")
    @Tag("tc-12")
    @Test
    public void userLoginLogout() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();
        dashBoardPage dashBoardPage = new dashBoardPage();

        loginPage.login("Admin", "admin123");

        assertTrue(loginPage.dashBoardPageDisplayed());

        new pimPage().open();
        String employeeListUrl = Driver.getDriver().getCurrentUrl();
        dashBoardPage.logout();

        assertTrue(loginPage.loginPageDisplayed());
        Driver.getDriver().get(employeeListUrl);
        assertTrue(loginPage.loginPageDisplayed());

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

    }

    @Tag("tc-04")
    @Test
    public void emptyUsernameShowsRequiredMessage() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("", "admin123");

        assertTrue(page.userNameRequiredText());
        assertFalse(page.passwordRequiredText());
        assertTrue(page.loginPageDisplayed());
    }

    @Tag("tc-05")
    @Test
    public void emptyPasswordShowsRequiredMessage() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("Admin", "");

        assertTrue(page.passwordRequiredText());
        assertFalse(page.userNameRequiredText());
        assertTrue(page.loginPageDisplayed());
    }

    @Tag("tc-20")
    @Test
    public void bothLoginFieldsAreRequired() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("", "");

        assertTrue(page.userNameRequiredText());
        assertTrue(page.passwordRequiredText());
        assertTrue(page.loginPageDisplayed());
    }

    @Tag("tc-21")
    @Test
    public void rejectsInvalidUsernameAndPasswordTogether() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage page = new loginPage();

        page.login("UnknownTestUser", "wrong-test-password");

        assertTrue(page.invalidCredDisplayed());
        assertTrue(page.loginPageDisplayed());
    }

    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
