package pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;
import java.util.List;

public class pimPage {

    private static final By ROW_CELLS = By.cssSelector(".oxd-table-cell");
    private static final By ROW_CHECKBOX = By.cssSelector(".oxd-checkbox-input");
    private static final By ROW_EDIT_BUTTON =
            By.xpath(".//button[.//i[contains(@class, 'bi-pencil-fill')]]");
    private static final By ROW_DELETE_BUTTON =
            By.xpath(".//button[.//i[contains(@class, 'bi-trash')]]");

    private static final By DELETE_CONFIRM_BUTTON =
            By.xpath("//button[contains(normalize-space(),'Yes, Delete')]");

    private static final By GET_EMP_ID =
            By.cssSelector(".oxd-grid-2 .oxd-input");

    private final WebDriverWait wait;

    @FindBy(linkText = "PIM")
    private WebElement pimLink;

    @FindBy(xpath = "//label[normalize-space()='Employee Name']/../following-sibling::div//input")
    WebElement employeeName;

    @FindBy(xpath = "//label[normalize-space()='Employee Id']/../following-sibling::div//input")
    WebElement employeeId;

    @FindBy(xpath = "//label[normalize-space()='Employment Status']/../following-sibling::div//div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-select-text ')]")
    WebElement employmentStatus;

    @FindBy(xpath = "//label[normalize-space()='Include']/../following-sibling::div//div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-select-text ')]")
    WebElement include;

    @FindBy(xpath = "//label[normalize-space()='Supervisor Name']/../following-sibling::div//input")
    WebElement supervisorName;

    @FindBy(xpath = "//label[normalize-space()='Job Title']/../following-sibling::div//div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-select-text ')]")
    WebElement jobTitle;

    @FindBy(xpath = "//label[normalize-space()='Sub Unit']/../following-sibling::div//div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-select-text ')]")
    WebElement subUnit;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Search']")
    WebElement searchBtn;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    WebElement resetBtn;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    WebElement addBtn;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "middleName")
    private WebElement middleNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(xpath = "//form[.//input[@name='firstName']]//label[normalize-space()='Employee Id']/../following-sibling::div//input")
    private WebElement newEmployeeId;

    @FindBy(xpath = "//form[.//input[@name='firstName']]//button[@type='submit' and normalize-space()='Save']")
    private WebElement saveEmployeeBtn;

    @FindBy(xpath = "//*[contains(@class,'oxd-toast--success')]//*[normalize-space()='Successfully Updated']")
    private WebElement updateSuccessToast;

    @FindBy(css = ".oxd-table-filter-header button")
    WebElement filterToggle;

    @FindBy(css = "[role='listbox'] [role='option']")
    List<WebElement> dropdownOptions;

    @FindBy(className = "oxd-table")
    WebElement employeeTable;

    @FindBy(css = ".oxd-table-header [role='columnheader']")
    List<WebElement> columnHeaders;

    @FindBy(css = ".oxd-table-body .oxd-table-row")
    List<WebElement> employeeRows;

    @FindBy(css = ".oxd-table-body .oxd-table-cell")
    List<WebElement> employeeCells;

    @FindBy(css = ".oxd-table-header .oxd-checkbox-input")
    WebElement selectAllCheckbox;

    @FindBy(css = ".oxd-table-body .oxd-checkbox-input")
    List<WebElement> employeeCheckboxes;

    @FindBy(css = ".oxd-table-body button:has(.bi-pencil-fill)")
    List<WebElement> editButtons;

    @FindBy(css = ".oxd-table-body button:has(.bi-trash)")
    List<WebElement> deleteButtons;

    @FindBy(xpath = "//button[contains(normalize-space(),'Delete Selected')]")
    WebElement deleteSelectedBtn;

    @FindBy(xpath = "//span[contains(normalize-space(),'Record') and contains(normalize-space(),'Found')]")
    WebElement recordCount;

    @FindBy(css = ".oxd-pagination button")
    List<WebElement> paginationButtons;

    @FindBy(xpath = "//button[contains(normalize-space(),'No, Cancel')]")
    WebElement cancelDeleteBtn;

//    Add employee tab

    @FindBy(xpath = "//li[contains(@class,'--visited')]//a[normalize-space()='Add Employee']")
    WebElement addEmployeeTab;

    @FindBy(xpath = "//li[contains(@class,'--visited')]//a[normalize-space()='Employee List']")
    WebElement employeeListTab;

    @FindBy(css = ".orangehrm-middlename")
    WebElement enterNewEmpMiddleName;

    @FindBy(css = ".orangehrm-firstname")
    public WebElement enterNewEmpFirstName;

    @FindBy(css = ".orangehrm-lastname")
    public WebElement enterNewEmpLastName;

    @FindBy(css = ".oxd-grid-2 .oxd-input")
    WebElement enterEmployeeId;

    @FindBy(css = ".employee-image-action")
    WebElement addProfilePictureBtn;

    @FindBy(css = ".oxd-switch-input")
    WebElement createLoginDetailsToggle;

    @FindBy(css = ".oxd-grid-2 .user-password-cell input[type='password']")
    WebElement enterPassword;

    @FindBy(css = ".oxd-grid-2 .oxd-grid-item:not(.user-password-cell) input[type='password']]")
    WebElement confirmPassword;

    @FindBy(css = ".oxd-input[autocomplete]")
    WebElement enterUserName;

    @FindBy(css = ".oxd-button--ghost")
    WebElement cancelEmpBtn;

    @FindBy(css = ".oxd-button--secondary")
    public WebElement saveEmpBtn;

    @FindBy(xpath = "//label[normalize-space()='Enabled']/input")
    WebElement enabledRadio;

    @FindBy(xpath = "//label[normalize-space()='Disabled']/input")
    WebElement disabledRadio;

    @FindBy(xpath = "//span[normalize-space(.)='No Records Found']")
    private WebElement noRecordsFound;

    @FindBy(css = ".oxd-input-field-error-message")
    private WebElement errorMsg;


    public pimPage() {
        wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        PageFactory.initElements(Driver.getDriver(), this);
    }

    public void open() {
        click(pimLink);
        wait.until(ExpectedConditions.visibilityOf(searchBtn));
    }

    public boolean errorMsgDisplayed() {
        return errorMsg.isDisplayed();
    }

    public void enterEmployeeId(String id) {
        enterText(employeeId, id);
    }

    public String getEmployeeIdFilter() {
        return employeeId.getDomProperty("value");
    }

    public void selectEmployeeName(String searchText, String suggestion) {
        enterText(employeeName, searchText);
        clickOption(suggestion);
    }

    public void selectSupervisorName(String searchText, String suggestion) {
        enterText(supervisorName, searchText);
        clickOption(suggestion);
    }

    public void selectEmploymentStatus(String value) {
        selectDropdownOption(employmentStatus, value);
    }

    public void selectInclude(String value) {
        selectDropdownOption(include, value);
    }

    public void selectJobTitle(String value) {
        selectDropdownOption(jobTitle, value);
    }

    public void selectSubUnit(String value) {
        selectDropdownOption(subUnit, value);
    }

    public void search() {
        click(searchBtn);
    }

    public void reset() {
        click(resetBtn);
    }

    public void clickAdd() {
        click(addBtn);
    }

    public String addRandomEmployee() {
        Faker faker = new Faker();
        return addEmployee(faker.name().firstName(), faker.name().firstName(), faker.name().lastName());
    }

    public String addEmployee(String firstName, String middleName, String lastName) {
        clickAdd();
        fillEmployeeNames(firstName, middleName, lastName);
        String id = getFormEmployeeId();
        submitEmployeeForm();
        wait.until(ExpectedConditions.urlContains("/pim/viewPersonalDetails/empNumber/"));
        return id;
    }

    public void fillEmployeeNames(String firstName, String middleName, String lastName) {
        enterText(firstNameInput, firstName);
        enterText(middleNameInput, middleName);
        enterText(lastNameInput, lastName);
    }

    public String getFormEmployeeId() {
        return wait.until(driver -> {
            String value = newEmployeeId.getDomProperty("value");
            return value == null || value.isBlank() ? null : value;
        });
    }

    public void submitEmployeeForm() {
        click(saveEmployeeBtn);
    }

    public void waitForRequiredNameError(String fieldName) {
        By requiredNameError = By.xpath("//input[@name='" + fieldName + "']"
                + "/parent::div/following-sibling::span[normalize-space()='Required']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(requiredNameError));
    }

    public void waitForNameValidationError(String fieldName) {
        By nameError = By.xpath("//input[@name='" + fieldName + "']"
                + "/parent::div/following-sibling::span[contains(@class, 'oxd-input-field-error-message')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameError));
    }

    public List<String> getSearchFilters() {
        return List.of(employeeName.getDomProperty("value"), getEmployeeIdFilter(), employmentStatus.getText(),
                include.getText(), supervisorName.getDomProperty("value"), jobTitle.getText(), subUnit.getText());
    }

    public void waitForOnlyEmployeeWithId(String id) {
        wait.until(ExpectedConditions.refreshed(driver -> {
            List<WebElement> rows = employeeRows;
            return rows.size() == 1 && rowHasId(rows.get(0), id);
        }));
    }

    public void toggleFilters() {
        click(filterToggle);
    }

    public String getRecordCountText() {
        return wait.until(ExpectedConditions.visibilityOf(recordCount)).getText();
    }

    public List<String> getColumnHeaders() {
        return columnHeaders.stream()
                .map(WebElement::getText)
                .filter(label -> !label.isBlank())
                .toList();
    }

    public List<List<String>> getEmployeeRows() {
        return employeeRows.stream()
                .map(row -> row.findElements(ROW_CELLS).stream()
                        .map(WebElement::getText)
                        .toList())
                .toList();
    }

    public boolean hasEmployeeWithId(String id) {
        return employeeRows.stream().anyMatch(row -> rowHasId(row, id));
    }

    public void waitForEmployeeWithId(String id) {
        findEmployeeRow(id);
    }

    public void waitForNoEmployeesFound() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='No Records Found']")));
    }

    public boolean noRecordFindDisplayed() {
        return noRecordsFound.isDisplayed();
    }

    public void editEmployee(String id) {
        click(findEmployeeRow(id).findElement(ROW_EDIT_BUTTON));
    }

    public void updateEmployeeFirstName(String firstName) {
        wait.until(driver -> {
            String currentName = firstNameInput.getDomProperty("value");
            return currentName != null && !currentName.isBlank();
        });
        enterText(firstNameInput, firstName);
        submitEmployeeForm();
        wait.until(ExpectedConditions.visibilityOf(updateSuccessToast));
    }

    public void updateEmployeeLastName(String lastName) {
        getFormEmployeeId();
        enterText(lastNameInput, lastName);
        submitEmployeeForm();
        wait.until(ExpectedConditions.visibilityOf(updateSuccessToast));
    }

    public String getProfileLastName() {
        return lastNameInput.getDomProperty("value");
    }

    public String getProfileFirstName() {
        return firstNameInput.getDomProperty("value");
    }

    public String getEmployeeFirstAndMiddleNames(String id) {
        return findEmployeeRow(id).findElements(ROW_CELLS).get(2).getText().trim();
    }

    public String getEmployeeLastName(String id) {
        return findEmployeeRow(id).findElements(ROW_CELLS).get(3).getText().trim();
    }

    public void openDeleteDialogForEmployee(String id) {
        click(findEmployeeRow(id).findElement(ROW_DELETE_BUTTON));
        wait.until(ExpectedConditions.visibilityOfElementLocated(DELETE_CONFIRM_BUTTON));
    }

    public void selectEmployee(String id) {
        selectCheckbox(findEmployeeRow(id).findElement(ROW_CHECKBOX));
    }

    public void selectAllEmployees() {
        selectCheckbox(selectAllCheckbox);
    }

    public void openDeleteSelectedDialog() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(deleteSelectedBtn));
        new Actions(Driver.getDriver()).moveToElement(button).click().perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(DELETE_CONFIRM_BUTTON));
    }

    public void confirmDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(DELETE_CONFIRM_BUTTON)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(DELETE_CONFIRM_BUTTON));
    }

    public void cancelDelete() {
        click(cancelDeleteBtn);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(DELETE_CONFIRM_BUTTON));
    }

    public String getEmployeeIdAddEmployee(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(GET_EMP_ID));
        enterEmployeeId.click();
        return enterEmployeeId.getAttribute("_value");
    }

    public void goToPage(int pageNumber) {
        String pageText = Integer.toString(pageNumber);
        WebElement pageButton = wait.until(driver -> paginationButtons.stream()
                .filter(button -> pageText.equals(button.getText().trim()))
                .findFirst()
                .orElse(null));
        click(pageButton);
    }

    private void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void enterText(WebElement field, String value) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(field));
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        input.sendKeys(value);
    }

    private void selectDropdownOption(WebElement dropdown, String value) {
        click(dropdown);
        clickOption(value);
    }

    private void clickOption(String label) {
        WebElement option = wait.until(driver -> dropdownOptions.stream()
                .filter(element -> element.isDisplayed() && label.equals(element.getText().trim()))
                .findFirst()
                .orElse(null));
        click(option);
    }

    private WebElement findEmployeeRow(String id) {
        return wait.until(ExpectedConditions.refreshed(driver -> employeeRows.stream()
                .filter(row -> rowHasId(row, id))
                .findFirst()
                .orElse(null)));
    }

    private boolean rowHasId(WebElement row, String id) {
        List<WebElement> cells = row.findElements(ROW_CELLS);
        // The employee ID follows the selection checkbox.
        return cells.size() > 1 && id.equals(cells.get(1).getText().trim());
    }

    private void selectCheckbox(WebElement checkbox) {
        WebElement input = checkbox.findElement(By.xpath("../input[@type='checkbox']"));
        if (!input.isSelected()) {
            click(checkbox);
        }
    }

//    Add Employee Tab Methods
    public boolean addEmployeeTabOpen(){
        return addEmployeeTab.isDisplayed();
    }

    public WebElement successToast() {
        return wait.until(ExpectedConditions.visibilityOf(Driver.getDriver().findElement(By.cssSelector(".oxd-toast--success"))));
    }

    public void enterNewEmployeeDetails(String firstName, String middleName, String lastName, String empId, Boolean loginDetails ){
        enterNewEmpFirstName.sendKeys(firstName);
        enterNewEmpMiddleName.sendKeys(middleName);
        enterNewEmpLastName.sendKeys(lastName);
        enterEmployeeId.clear();
        enterEmployeeId.sendKeys(empId);
        if (loginDetails) {
           enterUserName.sendKeys(firstName+"." + lastName);
           enterPassword.sendKeys("newPassword12!");
           confirmPassword.sendKeys("newPassword12!");
        }
        saveEmpBtn.click();
    }

    public void searchForEmployeeId(String employeeId) {
        open();
        enterEmployeeId(employeeId);
        search();
        waitForEmployeeWithId(employeeId);
    }
}
