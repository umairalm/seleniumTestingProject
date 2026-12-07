package orangeHrm;

import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchTest {

    private pimPage pimPage = new pimPage();

//    @BeforeEach
//    void openEmployeeList() {
//        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//        new loginPage().login("Admin", "admin123");
//        pimPage.open();
//    }

    @Test
    public void createuserAndSearch() {

        Driver.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Faker faker = new Faker();

        loginPage loginPage = new loginPage();
        loginPage.login("Admin", "admin123");

        pimPage.clickAdd();

        String firstName = faker.name().firstName();
        String middleName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String empId = "EMP-000";
        pimPage.enterNewEmployeeDetails(firstName,middleName,lastName, empId, false);

        assertTrue(pimPage.successToast().isDisplayed());

        pimPage.searchForEmployeeId(empId);
        assertEquals(firstName + " " + middleName, pimPage.getEmployeeFirstAndMiddleNames(empId));
        assertEquals(lastName, pimPage.getEmployeeLastName(empId));

        pimPage.openDeleteDialogForEmployee(empId);
        pimPage.confirmDelete();

        pimPage.enterEmployeeId(empId);
        pimPage.search();
        assertTrue(pimPage.noRecordFindDisplayed());


        Driver.closeDriver();
    }
}
