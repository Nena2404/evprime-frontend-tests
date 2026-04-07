package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateEditEventPage extends BasePage {

    private By eventTitle = By.name("title");
    private By eventImage = By.name("image");
    private By eventDate = By.name("date");
    private By eventLocation = By.name("location");
    private By eventDescription = By.cssSelector("textarea[name=\"description\"]");
    private By createUpdateEventButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/form/div/button");
    private By formValidationErrorMessage = By.xpath("//*[@id=\"root\"]/div/h2");
    private By hoverButton = By.xpath("//*[@id=\"root\"]/div/div[2]/button");
    private By editButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[2]/button[1]");
    private By editButtonColor = By.name("background-color");
    private By deleteButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[1]/div[1]/button");
    private By updateEventButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/form/div/button");
    private By eventTitleText = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[1]/div[1]/h2");
    private By deleteButtonConfirm = By.xpath("/html/body/div[2]/div[3]/div/div/button[1]");
    private By noButton = By.xpath("/html/body/div[2]/div[3]/div/div/button[2]");
    private By backButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[2]/button[2]");
    private By backButtonColor = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[2]/button[2]");
    private By updateEventButtonColor = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/form/div/button");
    private By backButtonText = By.xpath("//*[contains(text(),'Back')]");

    public CreateEditEventPage(WebDriver driver) {
        super(driver);
    }

    public void insertEventTitle(String value) {
        insertText(eventTitle, value);
    }

    public void insertEventImage(String value) {
        insertText(eventImage, value);
    }

    public void insertEventDate(String value) {
        insertText(eventDate, value);
    }

    public void insertEventLocation(String value) {
        insertText(eventLocation, value);
    }

    public void insertEventDescription(String value) {
        insertText(eventDescription, value);
    }

    public void clickCreateUpdateEventButton() {
        clickElement(createUpdateEventButton);
    }

    public String getFormValidationErrorMessage() {
        return getTextFromElement(formValidationErrorMessage);
    }

    public void clickHoverButton() {
        clickElement(hoverButton);
    }

    public void clickEditButton() {
        clickElement(editButton);
    }

    public String getEditButtonColor() {
        return driver.findElement(editButtonColor).getCssValue("background-color");
    }

    public void clickUpdateEventButton() {
        clickElement(updateEventButton);
    }

    public String getTextFromEventTitle() {
        return getTextFromElement(eventTitleText);
    }

    public void clearEventTitle() {
        driver.findElement(eventTitle).clear();
    }

    public void clickDeleteButton() {
        clickElement(deleteButton);
    }

    public void clickDeleteButtonConfirm() {
        clickElement(deleteButtonConfirm);
    }

    public void clickNoButton() {
        clickElement(noButton);
    }

    public void clickBackButton() {
        clickElement(backButton);
    }

    public String getBackButtonColor() {
        return driver.findElement(backButtonColor).getCssValue("background-color");
    }

    public String getUpdateEventButtonColor() {
        return driver.findElement(updateEventButtonColor).getCssValue("background-color");
    }

    public void clickBackButtonText() {
        driver.findElement(backButtonText).click();
    }
}
