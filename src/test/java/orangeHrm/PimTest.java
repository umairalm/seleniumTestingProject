package orangeHrm;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PimTest {

    private pimPage pim;
    private String employeeId;

    @BeforeEach
    void createEmployee() {
        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        new loginPage().login("Admin", "admin123");
        pim = new pimPage();
        pim.open();
        employeeId = pim.addRandomEmployee();
    }

    @Test
    void addEmployeeAppearsInEmployeeList() {
        searchForEmployee();
    }

    @Test
    void updateEmployeeFirstName() {
        String updatedFirstName = "UpdatedEmployee";

        searchForEmployee();
        pim.editEmployee(employeeId);
        pim.updateEmployeeFirstName(updatedFirstName);

        searchForEmployee();
        String savedNames = pim.getEmployeeFirstAndMiddleNames(employeeId);
        assertTrue(savedNames.equals(updatedFirstName) || savedNames.startsWith(updatedFirstName + " "),
                "Expected first name " + updatedFirstName + " for employee " + employeeId
                        + " but the list showed " + savedNames);
    }

    @Test
    void deleteNewlyCreatedEmployee() {
        searchForEmployee();
        pim.openDeleteDialogForEmployee(employeeId);
        pim.confirmDelete();
        pim.waitForNoEmployeesFound();
    }

    private void searchForEmployee() {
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
