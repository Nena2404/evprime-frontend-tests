package evprimefrontendtests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CreateUserLoginPage;
import pages.SidePanel;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateUserLoginPageTests {

    private WebDriver driver;
    private ChromeOptions options;
    private SidePanel sidePanel;
    private CreateUserLoginPage createUserLoginPage;


    @BeforeEach
    public void setUp() {
        options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        //sidePanel.navigateTo("http://localhost:3000/");
        driver.get("http://localhost:3000/");
        sidePanel = new SidePanel(driver);
        createUserLoginPage = new CreateUserLoginPage(driver);
    }

    //CREATE USER TESTS

    @Test
    public void successfulCreateUser() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();

        String time = "" + System.currentTimeMillis();

        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("name" + time + "@mail.com");
        createUserLoginPage.insertPassword("password" + time);
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        assertEquals("http://localhost:3000/", driver.getCurrentUrl());
    }

    @Test
    public void unsuccessfulLoginEmailExistNoPasswordValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();

        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("name@mail.com");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        assertEquals("Email exists already.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("Invalid password. Must be at least 6 characters long.", createUserLoginPage.getSecondErrorMessagePass());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());

    }

    @Test
    public void unsuccessfulLoginNoPasswordValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();

        String time = "" + System.currentTimeMillis();

        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("name" + time + "@mail.com");
        Thread.sleep(1000);
        createUserLoginPage.clickGoButton();
        Thread.sleep(5000);

        assertEquals("Invalid password. Must be at least 6 characters long.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());

    }

    @Test
    public void unsuccessfulLoginNoEmailValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();

        createUserLoginPage.insertPassword("password");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        assertEquals("Invalid email.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateUserEmailAlreadyExists() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();
        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("name@mail.com");
        createUserLoginPage.insertPassword("password");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        assertEquals("Email exists already.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateUserWrongEmailValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();
        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("namemail.com");
        createUserLoginPage.insertPassword("password");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        assertEquals("Invalid email.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());
    }

    @Test
    public void emptyFieldsCreateUser() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();
        Thread.sleep(2000);
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        assertEquals("Invalid email.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("Invalid password. Must be at least 6 characters long.", createUserLoginPage.getSecondErrorMessagePass());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateUserShortPassword() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickChangeStateButton();

        String time = "" + System.currentTimeMillis();

        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("name" + time + "@mail.com");
        createUserLoginPage.insertPassword("pass");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        assertEquals("Invalid password. Must be at least 6 characters long.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("User signup failed due to validation errors.", createUserLoginPage.getFormValidationErrorMessage());
    }

//LOGIN

@Test
public void successfulLoginUser() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();
    createUserLoginPage.clickEmailField();
    createUserLoginPage.insertEmail("email@mail.com");
    createUserLoginPage.insertPassword("123456789");
    createUserLoginPage.clickGoButton();
    Thread.sleep(3000);

    assertEquals("http://localhost:3000/", driver.getCurrentUrl());

}

@Test
public void unsuccessfulLoginEmptyFields() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();
    createUserLoginPage.clickGoButton();
    Thread.sleep(2000);

    assertEquals("Authentication failed.", createUserLoginPage.getFormValidationErrorMessage());
}

@Test
public void unsuccessfulLoginWrongPassword() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();
    createUserLoginPage.clickEmailField();
    createUserLoginPage.insertEmail("email@mail.com");
    createUserLoginPage.insertPassword("wrongpass");
    createUserLoginPage.clickGoButton();
    Thread.sleep(3000);

    assertEquals("Invalid email or password entered.",createUserLoginPage.getFirstErrorMessage());
    assertEquals("Invalid credentials.",createUserLoginPage.getFormValidationErrorMessage());

}

    @Test
    public void unsuccessfulLoginEmptyPasswordField() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.clickEmailField();
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        assertEquals("Invalid email or password entered.", createUserLoginPage.getFirstErrorMessage());
        assertEquals("Invalid credentials.", createUserLoginPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulLoginEmptyEmailField() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        assertEquals("Authentication failed.", createUserLoginPage.getFormValidationErrorMessage());

    }

@Test
public void unsuccessfulLoginNonExistingEmail() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();

    String time = "" + System.currentTimeMillis();

    createUserLoginPage.clickEmailField();
    createUserLoginPage.insertEmail("name" + time + "@mail.com");
    createUserLoginPage.insertPassword("123456789");
    createUserLoginPage.clickGoButton();
    Thread.sleep(3000);

    assertEquals("Authentication failed.", createUserLoginPage.getFormValidationErrorMessage());
}

@Test
public void goButtonColor() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();

    String actualColor = createUserLoginPage.getGoButtonColor();

    assertEquals("rgba(48, 79, 254, 1)", actualColor);

}

@Test
public void createUserLoginButtonColor() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);
    sidePanel.clickLoginButton();

    String actualColor = createUserLoginPage.getCreateUserLoginButtonColor();

    assertEquals("rgba(156, 39, 176, 1)",actualColor );

}

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}
