package orangeHrm;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.loginPage;
import pages.pimPage;
import utilities.Driver;

import java.time.Duration;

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

    @Test
    void oneCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(1);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName,lastName);
    }

    @Test
    void oneCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(1);
        createEmpSaved(firstName,lastName);
    }

    @Test
    void twoCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(2);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName,lastName);
    }

    @Test
    void twoCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(2);
        createEmpSaved(firstName,lastName);
    }

    @Test
    void thirtyCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(30);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName,lastName);
    }

    @Test
    void thirtyCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(30);

        createEmpSaved(firstName,lastName);
    }

    @Test
    void twentyNineCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(29);
        String lastName = faker.name().lastName();

        createEmpSaved(firstName,lastName);
    }

    @Test
    void twentyNineCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(29);

        createEmpSaved(firstName,lastName);
    }

    @Test
    void thirtyOneCharacterFirstName(){
        Faker faker = new Faker();

        String firstName = "A".repeat(31);
        String lastName = faker.name().lastName();
        createEmpDenied(firstName,lastName);
    }

    @Test
    void thirtyOneCharacterLastName(){
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = "B".repeat(31);

        createEmpDenied(firstName,lastName);
    }


    private void searchForEmployee(String employeeId) {
        pim.open();
        pim.enterEmployeeId(employeeId);
        pim.search();
        pim.waitForEmployeeWithId(employeeId);
    }

    private void createEmpSaved(String firstName, String lastName) {
        pim.clickAdd();
        pim.enterNewEmpFirstName.sendKeys(firstName);
        pim.enterNewEmpLastName.sendKeys(lastName);
        pim.saveEmpBtn.click();
        assertTrue(pim.successToast().isDisplayed());
    }

    private void createEmpDenied(String firstName, String lastName) {
        pim.clickAdd();
        pim.enterNewEmpFirstName.sendKeys(firstName);
        pim.enterNewEmpLastName.sendKeys(lastName);
        try {
            pim.saveEmpBtn.click();

            // Wait for the application to process the submission
            Thread.sleep(1500);

            // Verify employee was not saved
            assertTrue(pim.addEmployeeTabOpen());
            assertTrue(pim.addEmployeeTabOpen());

        } catch (ElementClickInterceptedException | InterruptedException e) {
            System.out.println("Save click was intercepted: " + e.getMessage());
        }
    }


    @AfterEach
    void closeBrowser() {
        Driver.closeDriver();
    }
}
