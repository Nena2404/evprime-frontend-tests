package evprimefrontendtests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CreateEditEventPage;
import pages.CreateUserLoginPage;
import pages.SidePanel;

import static org.junit.jupiter.api.Assertions.*;
import static utils.DateBuilder.*;

public class EventsTests {

    private WebDriver driver;
    private ChromeOptions options;
    private SidePanel sidePanel;
    private CreateUserLoginPage createUserLoginPage;
    private CreateEditEventPage createEditEventPage;


    @BeforeEach
    public void setUp() {
        options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        // sidePanel.navigateTo("http://localhost:3000/");
        driver.get("http://localhost:3000/");
        sidePanel = new SidePanel(driver);
        createUserLoginPage = new CreateUserLoginPage(driver);
        createEditEventPage = new CreateEditEventPage(driver);

    }

    @Test
    public void createEventTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(6000);
        sidePanel.clickLoginButton();

        String mail = currentTime() + "@mail.com";
        String password = "123456789";

        //create new user
        createUserLoginPage.clickChangeStateButton();
        createUserLoginPage.insertEmail(currentTime() + "@mail.com");
        createUserLoginPage.insertPassword(password);
        createUserLoginPage.clickGoButton();

        // login
        Thread.sleep(7000);
        sidePanel.clickLoginButton();
        Thread.sleep(5000);
        createUserLoginPage.insertEmail(mail);
        createUserLoginPage.insertPassword(password);
        createUserLoginPage.clickGoButton();

        // go to event creation
        Thread.sleep(3000);
        sidePanel.hoverPlusSign();
        sidePanel.clickAddEventButton();

        //insert event information
        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();
    }

    @Test
    public void eventCardClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();

        assertEquals(EVENTS_URL, driver.getCurrentUrl());
    }

    @Test
    public void backButtonClick() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(1000);
        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();
        Thread.sleep(2000);
        sidePanel.clickBackButton();
        Thread.sleep(2000);

        assertEquals(EVENTS_URL, driver.getCurrentUrl());
    }

    @Test
    public void unsuccessfulCreateEventNoEventTitleValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();

        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateEventNoEventImageValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateEventNoEventDateValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateEventNoEventLocationValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateEventNoEventDescriptionValue() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

    @Test
    public void unsuccessfulCreateEventInvalidURLImage() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2000);

        createEditEventPage.insertEventTitle("Festival");
        createEditEventPage.insertEventImage("images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Arena Boris Trajkovski");

        createEditEventPage.clickCreateUpdateEventButton();

        assertEquals(NEWEVENT_URL, driver.getCurrentUrl());
        assertEquals("Unexpected Application Error!", createEditEventPage.getFormValidationErrorMessage());
    }

//EVENT PAGE

    @Test
    public void eventPageDisplayed() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        sidePanel.clickEventButton();
        sidePanel.clickEventCard();

        assertEquals(EVENTCARD_URL, driver.getCurrentUrl());

    }

    @Test
    public void editEvent() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        sidePanel.clickEventButton();
        Thread.sleep(1500);
        sidePanel.clickEventCard();
        createEditEventPage.clickEditButton();
        Thread.sleep(1500);
        createEditEventPage.clearEventTitle();

        createEditEventPage.insertEventTitle("Update title");
        Thread.sleep(1500);
        createEditEventPage.clickUpdateEventButton();

        assertEquals("Festival Update title", createEditEventPage.getTextFromEventTitle());

        // BUG: The title is not cleared when editing and the new text is added next to the old title.
    }

    @Test
    public void successfulDeleteEvent() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2500);

        createEditEventPage.insertEventTitle("Test event");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Skopje");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        sidePanel.clickEventButton();
        Thread.sleep(1500);
        sidePanel.clickEventCard();
        createEditEventPage.clickDeleteButton();
        createEditEventPage.clickDeleteButtonConfirm();

        assertFalse(sidePanel.isEventVisible("Test event"));

    }

    @Test
    public void cancelDeleteEvent() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();
        Thread.sleep(2500);

        createEditEventPage.insertEventTitle("Canceled Concert");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Skopje");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        sidePanel.clickEventButton();
        Thread.sleep(1500);
        sidePanel.clickEventCard();
        createEditEventPage.clickDeleteButton();
        Thread.sleep(1500);
        createEditEventPage.clickNoButton();

        assertTrue(sidePanel.isEventVisible("Canceled Concert"));

    }

    @Test
    public void eventCardBackButtonReturnToEventList() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(3000);

        sidePanel.clickLoginButton();
        Thread.sleep(2000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(2000);

        createEditEventPage.clickHoverButton();
        Thread.sleep(2000);
        sidePanel.clickAddEventButton();

        Thread.sleep(2500);

        createEditEventPage.insertEventTitle("Concert");
        createEditEventPage.insertEventImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f");
        createEditEventPage.insertEventDate("2026-03-14");
        createEditEventPage.insertEventLocation("Skopje");
        createEditEventPage.insertEventDescription("Be there!");

        createEditEventPage.clickCreateUpdateEventButton();

        sidePanel.clickEventButton();
        Thread.sleep(1500);
        sidePanel.clickEventCard();
        createEditEventPage.clickBackButton();
        Thread.sleep(1500);

        assertEquals(EVENTS_URL, driver.getCurrentUrl());
    }

    @Test
    public void backButtonColorTest() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);

        sidePanel.clickLoginButton();
        Thread.sleep(3000);
        createUserLoginPage.insertEmail("email@mail.com");
        createUserLoginPage.insertPassword("123456789");
        createUserLoginPage.clickGoButton();
        Thread.sleep(3000);

        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();
        Thread.sleep(4000);

        String actualBackButtonColor = createEditEventPage.getBackButtonColor();

        assertEquals("rgba(156, 39, 176, 1)", actualBackButtonColor);

        // NOTE: The "Back" button sometimes appears as "Back to events and is positioned differently.
        //While testing, I noticed that the Event details page looks different compare to manual usage.
    }

@Test
public void editUpdateButtonColorTest() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(2000);

    sidePanel.clickLoginButton();
    Thread.sleep(3000);
    createUserLoginPage.insertEmail("email@mail.com");
    createUserLoginPage.insertPassword("123456789");
    createUserLoginPage.clickGoButton();
    Thread.sleep(3000);

    sidePanel.clickEventButton();
    Thread.sleep(2000);
    sidePanel.clickEventCard();
    Thread.sleep(4000);
    createEditEventPage.clickEditButton();


    String actualUpdateEventButtonColor = createEditEventPage.getUpdateEventButtonColor();

assertEquals("rgba(46, 125, 50, 1)", actualUpdateEventButtonColor);

}

@Test
public void notLoggedInUserViewEventList() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(1000);
        sidePanel.clickEventButton();

        assertEquals(EVENTS_URL,driver.getCurrentUrl());

}

@Test
public void notLoggedInUserCannotSeeAddEventButton() throws InterruptedException {
    sidePanel.clickMenuIcon();
    Thread.sleep(1000);
    sidePanel.clickEventButton();

    assertFalse(sidePanel.isAddEventButtonVisible());

}

@Test
public void notLoggedInUserCannotSeeDeleteEventButton() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();
        Thread.sleep(2000);

    assertFalse(sidePanel.isDeleteButtonVisible());

}

    @Test
    public void notLoggedInUserCannotSeeEditButton() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();
        Thread.sleep(2000);

        assertFalse(sidePanel.isEditButtonVisible());

    }

    @Test
    public void notLoggedInUserClickBackButtonReturnsToEventList() throws InterruptedException {
        sidePanel.clickMenuIcon();
        Thread.sleep(2000);
        sidePanel.clickEventButton();
        Thread.sleep(2000);
        sidePanel.clickEventCard();
        Thread.sleep(6000);
        createEditEventPage.clickBackButtonText();
        Thread.sleep(4000);

        assertEquals(EVENTS_URL, driver.getCurrentUrl());


    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
