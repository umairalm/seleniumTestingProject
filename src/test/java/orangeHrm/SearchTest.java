package orangeHrm;

import net.datafaker.Faker;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest {

    @Tag("tc-05")
    @Test
    public void createuserAndSearch() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Faker faker = new Faker();

        loginPage loginPage = new loginPage();
        pimPage pimpage = new pimPage();
        loginPage.login("Admin", "");

//        Navigate to PIM page
        pimpage.open();
        pimpage.clickAdd();

        String firstName = faker.name().firstName();
        String middleName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String empId = "EMP-000";
        pimpage.enterNewEmployeeDetails(firstName,middleName,lastName, empId, false);


        Driver.closeDriver();
    }
}
