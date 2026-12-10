package orangeHrm;

import net.datafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.dashBoardPage;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserCreationFlowTest {

    private pimPage pimPage;

    @BeforeEach
    void openEmployeeList() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        new loginPage().login("Admin", "admin123");
        pimPage = new pimPage();
        pimPage.open();
    }

    @Tag("e2e")
    @Test
    public void createuserAndSearch() {
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String middleName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String empId = pimPage.addEmployee(firstName, middleName, lastName);

        pimPage.open();
        pimPage.enterEmployeeId(empId);
        pimPage.search();
        pimPage.waitForOnlyEmployeeWithId(empId);
        assertEquals(firstName + " " + middleName, pimPage.getEmployeeFirstAndMiddleNames(empId));
        assertEquals(lastName, pimPage.getEmployeeLastName(empId));

        pimPage.selectEmployee(empId);
        pimPage.openDeleteSelectedDialog();
        pimPage.confirmDelete();

        pimPage.enterEmployeeId(empId);
        pimPage.search();
        pimPage.waitForNoEmployeesFound();

        dashBoardPage dashBoardPage = new dashBoardPage();
        dashBoardPage.logout();

        assertTrue(new loginPage().loginPageDisplayed());
    }

    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
