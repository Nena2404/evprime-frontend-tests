package evprimefrontendtests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.ContactFormPage;
import pages.CreateUserLoginPage;
import pages.SidePanel;

import static org.junit.jupiter.api.Assertions.*;
import static utils.DateBuilder.CONTACT_URL;


public class ContactFormPageTests {

    private WebDriver driver;
    private ChromeOptions options;
    private SidePanel sidePanel;
    private ContactFormPage contactFormPage;
    private CreateUserLoginPage createUserLoginPage;

    @BeforeEach
    public void setUp() {
        options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        // sidePanel.navigateTo("http://localhost:3000/");
        driver.get("http://localhost:3000/");
        sidePanel = new SidePanel(driver);
        contactFormPage = new ContactFormPage(driver);
        createUserLoginPage = new CreateUserLoginPage(driver);
    }

    @Test
    public void notLoggedInUserCanSendMessage() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        Thread.sleep(4000);
        contactFormPage.clickNameField();
        Thread.sleep(2000);
        contactFormPage.insertName("Name value");
        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue@gmail.com");
        Thread.sleep(4000);
        contactFormPage.clickMessageField();
        Thread.sleep(10000);
        contactFormPage.insertMessageText("Text");
        Thread.sleep(5000);
        contactFormPage.sendButtonClick();

        assertFalse(driver.getCurrentUrl().contains("error"));
    }

    @Test
    public void loggedInUserCanSendMessage() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.clickEmailField();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(5000);

        sidePanel.clickContactButton();
        Thread.sleep(6000);
        contactFormPage.clickNameField();
        Thread.sleep(3000);
        contactFormPage.insertName("Name value");
        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue@gmail.com");
        Thread.sleep(4000);
        contactFormPage.clickMessageField();
        Thread.sleep(10000);
        contactFormPage.insertMessageText("Text");
        Thread.sleep(5000);
        contactFormPage.sendButtonClick();

        assertFalse(driver.getCurrentUrl().contains("error"));

    }

    @Test
    public void unsuccessfulMessageWithEmptyFields() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        contactFormPage.sendButtonClick();

        WebElement nameField = driver.findElement(By.name("name"));
        String errorMessage = nameField.getAttribute("validationMessage");

        assertEquals("Please fill out this field.", errorMessage);
    }

    @Test
    public void unsuccessfulMessageSentEmptyEmailField() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        contactFormPage.clickNameField();
        Thread.sleep(2000);
        contactFormPage.insertName("Name value");
        Thread.sleep(2000);
        contactFormPage.sendButtonClick();

        WebElement emailField = driver.findElement(By.name("email"));
        String errorMessage = emailField.getAttribute("validationMessage");

        assertEquals("Please fill out this field.", errorMessage);
    }

    @Test
    public void unsuccessfulMessageSentEmptyNameField() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        Thread.sleep(2000);
        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue@gmail.com");
        Thread.sleep(4000);
        contactFormPage.clickMessageField();
        Thread.sleep(10000);
        contactFormPage.insertMessageText("Text");
        Thread.sleep(5000);
        contactFormPage.sendButtonClick();

        WebElement nameField = driver.findElement(By.name("name"));
        String errorMessage = nameField.getAttribute("validationMessage");

        assertEquals("Please fill out this field.", errorMessage);
    }

    @Test
    public void unsuccessfulMessageSentEmptyMessageField() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        contactFormPage.clickNameField();
        Thread.sleep(2000);
        contactFormPage.insertName("Name value");
        Thread.sleep(2000);
        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue@gmail.com");
        Thread.sleep(2000);
        contactFormPage.clickMessageField();
        Thread.sleep(2000);
        contactFormPage.sendButtonClick();

        WebElement messageField = driver.findElement(By.cssSelector("textarea[name='description']"));
        String errorMessage = messageField.getAttribute("validationMessage");

        assertEquals("Please fill out this field.", errorMessage);
    }

    @Test
    public void unsuccessfulSentMessageInvalidEmail() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();
        contactFormPage.clickNameField();
        Thread.sleep(2000);
        contactFormPage.insertName("Name value");
        Thread.sleep(2000);
        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue.gmail.com");
        Thread.sleep(2000);
        contactFormPage.clickMessageField();
        Thread.sleep(2000);
        contactFormPage.insertMessageText("Text");
        Thread.sleep(8000);
        contactFormPage.sendButtonClick();

        WebElement emailField = driver.findElement(By.name("email"));
        String errorMessage = emailField.getAttribute("validationMessage");

        assertEquals("Please include an '@' in the email address. 'emailvalue.gmail.com' is missing an '@'.", errorMessage);

    }

    @Test
    public void sendMessageWithLongText() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        contactFormPage.clickNameField();
        Thread.sleep(2000);
        contactFormPage.insertName("Name value");

        contactFormPage.clickEmailField();
        contactFormPage.insertEmail("emailvalue@gmail.com");

        contactFormPage.clickMessageField();
        Thread.sleep(2000);

        String longText = "";
        for (int i = 0; i < 100; i++) {
            longText += "Test123 ";
        }
        contactFormPage.insertMessageText(longText);

        Thread.sleep(5000);
        assertEquals(longText, contactFormPage.getMessageTextValue());

        contactFormPage.sendButtonClick();

        assertFalse(driver.getCurrentUrl().contains("error"));
    }

    @Test
    public void sendButtonColorTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualColor = contactFormPage.getSendButtonColor();

        assertEquals("rgba(48, 79, 254, 1)", actualColor);

    }

    @Test
    public void sendButtonFontTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualFont = contactFormPage.getSendButtonFont();

        assertEquals("\"Josefin Sans\"", actualFont);
    }

    @Test
    public void sendButtonFontSizeTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualFontSize = contactFormPage.getSendButtonFontSize();

        assertEquals("14px", actualFontSize);
    }

    @Test
    public void titleFontSizeTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualTitleFontSize = contactFormPage.getTitleFontSize();

        assertEquals("60px", actualTitleFontSize);
    }

    @Test
    public void addressFontWeightTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualAddressFontWeight = contactFormPage.getAddressFontWeight();

        assertEquals("700", actualAddressFontWeight);
    }

    @Test
    public void addressNameFontWeightTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        String actualAddressNameFontWeight = contactFormPage.getAddressNameFontWeight();

        assertEquals("400", actualAddressNameFontWeight);

    }


    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}







