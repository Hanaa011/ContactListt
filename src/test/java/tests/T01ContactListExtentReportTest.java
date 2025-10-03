package tests;

import Pages.AddContactPage;
import Pages.ContactListPage;
import Pages.LoginPage;
import com.aventstack.extentreports.Status;
import com.github.javafaker.Faker;
import utilis.CaptureScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import utilis.ConfigReader;
import utilis.Driver;
import utilis.ExtentReportManager;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Locale;

public class T01ContactListExtentReportTest {
    /*
    Target: https://thinking-tester-contact-list.herokuapp.com/
    Test Scenario:
    1. Navigate to the application
    2. Create a new user account
    3. Login with the created user
    4. Add 5 different contacts
    5. Assert that all contacts are properly added and displayed
    Page Objects Needed:
    - LoginPage (registration and login elements)
    - ContactListPage (contact management elements)
    - ContactListPage (contact form elements)
    Assertions:
    - Verify successful user registration
    - Verify successful login
    - Verify each contact is added correctly
    - Verify total contact count equals 5
    Reporting Requirements:
    - Use ExtentReports
    - Add .info() logs for each major step
    - Use .pass() for successful assertions
    - Use .fail() for failed assertions with screenshots
    - Add system information (Browser, Environment, Tester)
    - Generate report with timestamp in filename
    */

    @AfterMethod
    void tearDown(){
        ExtentReportManager.flushReport();
        Driver.closeDriver();
    }

    // New method : Test adding contact with invalid email
    @Test
    void testAddContactWithInvalidEmail() {
        ExtentReportManager.createTest("Test Add Contact With Invalid Email");

        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

        // 1. Navigate to the application
        try {
            Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
            ExtentReportManager.log(Status.PASS,"User Navigates to Contactlist Page");
        } catch (Exception e){
            ExtentReportManager.log(Status.FAIL,"User failed to navigate Contactlist Page");
        }

        // 2. Create a new user account & 3. Login with the created user
        loginPage.signup.click();
        ExtentReportManager.log(Status.INFO,"User is Signing Up To the Application");

        loginPage.signUp(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.internet().password());

        if (contactListPage.logout.isDisplayed()){
            ExtentReportManager.log(Status.PASS,"User created succesfully");
        } else {
            ExtentReportManager.log(Status.FAIL,"User is not registered");
        }
        Assert.assertTrue(contactListPage.logout.isDisplayed());

        // 4. Add contact with invalid email
        contactListPage.addContact.click();
        ExtentReportManager.log(Status.INFO,"Attempting to add contact with invalid email");

        addContactPage.addContact(
                faker.name().firstName(),
                faker.name().lastName(),
                new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(faker.date().birthday()),
                "invalid-email", // Invalid email
                faker.phoneNumber().cellPhone().replaceAll("[^0-9]", ""),
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                faker.country().name());

        // Verify if contact was not added due to invalid email
        try {
            Thread.sleep(2000);
            String currentUrl = Driver.getDriver().getCurrentUrl();

            if (currentUrl.contains("addContact") || !contactListPage.addContact.isDisplayed()) {
                ExtentReportManager.log(Status.PASS, "System prevented adding contact with invalid email");
            } else {
                ExtentReportManager.log(Status.FAIL, "Contact was added despite invalid email");
            }
        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Error during invalid email test: " + e.getMessage());
        }

        // Return to main page to continue
        Driver.getDriver().navigate().back();
    }

    // New method - Test adding contact with invalid phone number
    @Test
    void testAddContactWithInvalidPhone() {
        ExtentReportManager.createTest("Test Add Contact With Invalid Phone");

        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

        // 1. Navigate to the application
        try {
            Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
            ExtentReportManager.log(Status.PASS,"User Navigates to Contactlist Page");
        } catch (Exception e){
            ExtentReportManager.log(Status.FAIL,"User failed to navigate Contactlist Page");
        }

        // 2. Create a new user account & 3. Login with the created user
        loginPage.signup.click();
        ExtentReportManager.log(Status.INFO,"User is Signing Up To the Application");

        loginPage.signUp(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.internet().password());

        if (contactListPage.logout.isDisplayed()){
            ExtentReportManager.log(Status.PASS,"User created succesfully");
        } else {
            ExtentReportManager.log(Status.FAIL,"User is not registered");
        }
        Assert.assertTrue(contactListPage.logout.isDisplayed());

        // 4. Add contact with invalid phone
        contactListPage.addContact.click();
        ExtentReportManager.log(Status.INFO,"Attempting to add contact with invalid phone");

        addContactPage.addContact(
                faker.name().firstName(),
                faker.name().lastName(),
                new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(faker.date().birthday()),
                faker.internet().emailAddress(),
                "abc", // Invalid phone number
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                faker.country().name());

        // Verify if contact was not added due to invalid phone
        try {
            Thread.sleep(2000); // Short wait
            String currentUrl = Driver.getDriver().getCurrentUrl();

            if (currentUrl.contains("addContact") || !contactListPage.addContact.isDisplayed()) {
                ExtentReportManager.log(Status.PASS, "System prevented adding contact with invalid phone");
            } else {
                ExtentReportManager.log(Status.FAIL, "Contact was added despite invalid phone");
            }
        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Error during invalid phone test: " + e.getMessage());
        }

        // Return to main page to continue
        Driver.getDriver().navigate().back();
    }

    // New method : Test adding contact with empty first name
    @Test
    void testAddContactWithEmptyFirstName() {
        ExtentReportManager.createTest("Test Add Contact With Empty First Name");

        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

        // 1. Navigate to the application
        try {
            Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
            ExtentReportManager.log(Status.PASS,"User Navigates to Contactlist Page");
        } catch (Exception e){
            ExtentReportManager.log(Status.FAIL,"User failed to navigate Contactlist Page");
        }

        // 2. Create a new user account & 3. Login with the created user
        loginPage.signup.click();
        ExtentReportManager.log(Status.INFO,"User is Signing Up To the Application");

        loginPage.signUp(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.internet().password());

        if (contactListPage.logout.isDisplayed()){
            ExtentReportManager.log(Status.PASS,"User created succesfully");
        } else {
            ExtentReportManager.log(Status.FAIL,"User is not registered");
        }
        Assert.assertTrue(contactListPage.logout.isDisplayed());

        // 4. Add contact with empty first name
        contactListPage.addContact.click();
        ExtentReportManager.log(Status.INFO,"Attempting to add contact with empty first name");

        addContactPage.addContact(
                "", // Empty first name
                faker.name().lastName(),
                new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(faker.date().birthday()),
                faker.internet().emailAddress(),
                faker.phoneNumber().cellPhone().replaceAll("[^0-9]", ""),
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                faker.country().name());

        // Verify if contact was not added due to empty first name
        try {
            Thread.sleep(2000); // Short wait
            String currentUrl = Driver.getDriver().getCurrentUrl();

            if (currentUrl.contains("addContact") || !contactListPage.addContact.isDisplayed()) {
                ExtentReportManager.log(Status.PASS, "System prevented adding contact with empty first name");
            } else {
                ExtentReportManager.log(Status.FAIL, "Contact was added despite empty first name");
            }
        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Error during empty first name test: " + e.getMessage());
        }

        // Return to main page to continue
        Driver.getDriver().navigate().back();
    }

    @Test
    void getDriverTest(){
        ExtentReportManager.createTest("Create Five Contacts Test Started");

        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

        // Test Scenario:
        // 1. Navigate to the application
        try {
            Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
            ExtentReportManager.log(Status.PASS,"User Navigates to Contactlist Page");
        } catch (Exception e){
            ExtentReportManager.log(Status.FAIL,"User failed to navigate Contactlist Page");
        }

        // 2. Create a new user account & 3. Login with the created user
        loginPage.signup.click();
        ExtentReportManager.log(Status.INFO,"User is Signing Up To the Application");

        loginPage.signUp(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.internet().password());

        if (contactListPage.logout.isDisplayed()){
            ExtentReportManager.log(Status.PASS,"User created succesfully");
        } else {
            ExtentReportManager.log(Status.FAIL,"User is not registered");
        }
        Assert.assertTrue(contactListPage.logout.isDisplayed());

        // 4. Add 5 different contacts - without refresh
        for (int i = 0; i<5; i++){
            // Wait until Add Contact button is ready
            wait.until(ExpectedConditions.elementToBeClickable(contactListPage.addContact));
            contactListPage.addContact.click();

            ExtentReportManager.log(Status.INFO,"Creating contact number : "+ i );
            addContactPage.addContact(faker.name().firstName(),
                    faker.name().lastName(),
                    new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(faker.date().birthday()),
                    faker.internet().emailAddress(),
                    faker.phoneNumber().cellPhone().replaceAll("[^0-9]", ""),
                    faker.address().streetAddress(),
                    faker.address().streetAddress(),
                    faker.address().city(),
                    faker.address().state(),
                    faker.address().zipCode(),
                    faker.country().name());

            // Wait until returning to main page
            wait.until(ExpectedConditions.urlContains("contactList"));
            wait.until(ExpectedConditions.visibilityOf(contactListPage.addContact));

            ExtentReportManager.log(Status.PASS,"Contact number "+i+" is created succesfully");
        }

        // 5. Assert that all contacts are properly added and displayed
        int rowCount = contactListPage.dataCount.size();
        if (rowCount==5){
            ExtentReportManager.log(Status.PASS,"Five contacts are created successfully");
        } else {
            ExtentReportManager.log(Status.FAIL,"Contacts are not created. Expected 5, found: " + rowCount);
            ExtentReportManager.getTest().addScreenCaptureFromPath(CaptureScreenshot.takeScreenshot(Driver.getDriver(), "contact_failure"));
        }
        Assert.assertEquals(rowCount,5);
    }
}