package orangeHrm;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PimTest {

    private pimPage pim;

    @BeforeEach
    void openEmployeeList() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        new loginPage().login("Admin", "admin123");
        pim = new pimPage();
        pim.open();
    }

    @Test
    void canFindNewEmployeeById() {
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String middleName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String employeeId = pim.addEmployee(firstName, middleName, lastName);

        searchForEmployee(employeeId);
        assertEquals(firstName + " " + middleName, pim.getEmployeeFirstAndMiddleNames(employeeId));
        assertEquals(lastName, pim.getEmployeeLastName(employeeId));
    }

    @Test
    void cannotAddEmployeeWithoutFirstAndLastName() {
        pim.clickAdd();
        pim.submitEmployeeForm();
        pim.waitForRequiredNameErrors();
    }

    @Test
    void resetClearsEmployeeIdFilter() {
        pim.enterEmployeeId("1234");
        assertEquals("1234", pim.getEmployeeIdFilter());

        pim.reset();
        assertEquals("", pim.getEmployeeIdFilter());
    }

    @Test
    void canChangeEmployeeFirstName() {
        String employeeId = pim.addRandomEmployee();
        String newFirstName = "UpdatedEmployee";

        searchForEmployee(employeeId);
        pim.editEmployee(employeeId);
        pim.updateEmployeeFirstName(newFirstName);

        searchForEmployee(employeeId);
        String savedNames = pim.getEmployeeFirstAndMiddleNames(employeeId);
        assertTrue(savedNames.equals(newFirstName) || savedNames.startsWith(newFirstName + " "),
                "Expected the name to start with " + newFirstName + ", but found " + savedNames);
    }

    @Test
    void deletedEmployeeDisappearsFromSearch() {
        String employeeId = pim.addRandomEmployee();
        searchForEmployee(employeeId);
        pim.openDeleteDialogForEmployee(employeeId);
        pim.confirmDelete();
        pim.waitForNoEmployeesFound();
    }

    private void searchForEmployee(String employeeId) {
        pim.open();
        pim.enterEmployeeId(employeeId);
        pim.search();
        pim.waitForEmployeeWithId(employeeId);
    }

    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
