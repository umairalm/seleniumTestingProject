package orangeHrm;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.loginPage;
import utilities.Driver;

public class loginTest {

    @Test
    public void userLoginLogout() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage loginPage = new loginPage();

        loginPage.login("Admin", "admin123");

        Assertions.assertTrue(loginPage.dashBoardPageDisplayed());

        Driver.closeDriver();
    }
}
