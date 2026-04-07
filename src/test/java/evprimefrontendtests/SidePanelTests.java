package evprimefrontendtests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CreateUserLoginPage;
import pages.SidePanel;

import static org.junit.jupiter.api.Assertions.*;
import static utils.DateBuilder.CONTACT_URL;

public class SidePanelTests {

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
        driver.get("http://localhost:3000/");
        sidePanel = new SidePanel(driver);
        createUserLoginPage = new CreateUserLoginPage(driver);
    }

    @Test
    public void burgerMenu() {
        sidePanel.clickMenuIcon();

        assertTrue(sidePanel.isHomeButtonVisible());
        assertTrue(sidePanel.isEventButtonVisible());
        assertTrue(sidePanel.isContactButtonVisible());
        assertTrue(sidePanel.isLoginButtonVisible());
    }

    @Test
    public void arrowButtonMenuClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(1500);
        sidePanel.clickArrowButton();

        assertTrue(sidePanel.isMenuClosed());
    }

    @Test
    public void homeButtonClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(1500);
        sidePanel.homeButton();

        assertEquals("http://localhost:3000/", driver.getCurrentUrl());
    }

    @Test
    public void eventsButtonClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickEventButton();

        assertEquals("http://localhost:3000/events", driver.getCurrentUrl());
    }


    @Test
    public void contactButtonClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickContactButton();

        assertEquals(CONTACT_URL, driver.getCurrentUrl());
    }

    @Test
    public void successfulLogoutTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(1500);
        sidePanel.clickLoginButton();

        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();

        Thread.sleep(2500);

        sidePanel.clickLogoutButton();

        Thread.sleep(1500);

       assertFalse(sidePanel.isAddEventButtonVisible());

    }


    @Test
    public void logout() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(8000);

        sidePanel.clickLogoutButton();

        assertTrue(sidePanel.isLoginButtonVisible());

    }

    @Test
    public void loginButtonIsNotVisibleWhenUserIsLoggedIn() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(6000);

        sidePanel.clickArrowButton();
        Thread.sleep(2000);

        sidePanel.clickMenuIcon();
        Thread.sleep(2000);

        assertFalse(sidePanel.isLoginButtonVisible());

        assertTrue(sidePanel.isLogoutButtonVisible());
    }


    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}

