package orangeHrm;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.dashBoardPage;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import java.util.List;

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

    @Tag("tc-06")
    @Tag("tc-08")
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

    @Tag("tc-07")
    @Test
    void cannotAddEmployeeWithoutFirstName() {
        checkRequiredName("", "Tester", "firstName");
    }

    @Tag("tc-07")
    @Test
    void cannotAddEmployeeWithoutLastName() {
        checkRequiredName("Taylor", "", "lastName");
    }

    private void checkRequiredName(String firstName, String lastName, String missingField) {
        pim.clickAdd();
        pim.fillEmployeeNames(firstName, "", lastName);
        String employeeId = pim.getFormEmployeeId();
        String addEmployeeUrl = Driver.getDriver().getCurrentUrl();
        pim.submitEmployeeForm();
        pim.waitForRequiredNameError(missingField);
        assertEquals(addEmployeeUrl, Driver.getDriver().getCurrentUrl());

        pim.open();
        pim.enterEmployeeId(employeeId);
        pim.search();
        pim.waitForNoEmployeesFound();
    }

    @Tag("tc-11")
    @Test
    void resetClearsEmployeeIdFilter() {
        String employeeId = pim.addRandomEmployee();
        pim.open();
        List<String> defaultFilters = pim.getSearchFilters();
        pim.enterEmployeeId(employeeId);
        pim.search();
        pim.waitForOnlyEmployeeWithId(employeeId);

        pim.reset();
        assertEquals(defaultFilters, pim.getSearchFilters());
    }

    @Tag("tc-10")
    @Tag("tc-14")
    @Test
    void canUpdateAndReopenEmployeeBeforeLogout() {
        String firstName = "Taylor";
        String employeeId = pim.addEmployee(firstName, "", "Tester");
        String newLastName = "UpdatedTester";

        searchForEmployee(employeeId);
        pim.editEmployee(employeeId);
        pim.updateEmployeeLastName(newLastName);

        searchForEmployee(employeeId);
        assertEquals(newLastName, pim.getEmployeeLastName(employeeId));
        pim.editEmployee(employeeId);
        assertEquals(employeeId, pim.getFormEmployeeId());
        assertEquals(firstName, pim.getProfileFirstName());
        assertEquals(newLastName, pim.getProfileLastName());

        new dashBoardPage().logout();
        assertTrue(new loginPage().loginPageDisplayed());
    }

    @Tag("employee-deletion")
    @Test
    void deletedEmployeeDisappearsFromSearch() {
        String employeeId = pim.addRandomEmployee();
        searchForEmployee(employeeId);
        pim.selectEmployee(employeeId);
        pim.openDeleteSelectedDialog();
        pim.confirmDelete();
        pim.waitForNoEmployeesFound();
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void oneCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(1);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void oneCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(1);
        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void twoCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(2);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void twoCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(2);
        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void thirtyCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(30);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void thirtyCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(30);

        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void twentyNineCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(29);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName, lastName);
    }

    @Tag("tc-06")
    @Tag("employee-name-boundary")
    @Test
    void twentyNineCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(29);

        createEmpSaved(firstName, lastName);
    }

    @Tag("employee-name-boundary")
    @Test
    void thirtyOneCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(31);
        String lastName = faker.name().lastName();
        createEmpDenied(firstName, lastName, "firstName");
    }

    @Tag("employee-name-boundary")
    @Test
    void thirtyOneCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(31);

        createEmpDenied(firstName, lastName, "lastName");
    }


    private void searchForEmployee(String employeeId) {
        pim.open();
        pim.enterEmployeeId(employeeId);
        pim.search();
        pim.waitForOnlyEmployeeWithId(employeeId);
    }

    private void createEmpSaved(String firstName, String lastName) {
        String employeeId = pim.addEmployee(firstName, "", lastName);
        searchForEmployee(employeeId);
        assertEquals(firstName, pim.getEmployeeFirstAndMiddleNames(employeeId));
        assertEquals(lastName, pim.getEmployeeLastName(employeeId));
    }

    private void createEmpDenied(String firstName, String lastName, String invalidField) {
        pim.clickAdd();
        pim.fillEmployeeNames(firstName, "", lastName);
        String addEmployeeUrl = Driver.getDriver().getCurrentUrl();
        pim.submitEmployeeForm();
        pim.waitForNameValidationError(invalidField);
        assertEquals(addEmployeeUrl, Driver.getDriver().getCurrentUrl());
    }

    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
