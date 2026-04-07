package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class ContactFormPage extends BasePage {

    private By nameField = By.name("name");
    private By emailField = By.name("email");
    private By messageField = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/form/div[1]/div[3]/div");
    private By messageText = By.cssSelector("textarea[name='description']");
    private By sendButton = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/form/div[1]/button");
    private By titleFontSize = By.cssSelector("#root > div > div > main > div.MuiBox-root.css-15nuk2p > form > div.MuiStack-root.css-tv0re2-MuiStack-root > h2");
    private By addressFontWeight = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/form/div[2]/div[1]/div[1]/p");
    private By addressNameFontWeight = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/form/div[2]/div[2]/p[1]");

    public ContactFormPage(WebDriver driver) {
        super(driver);
    }

    public void clickNameField() {
        clickElement(nameField);
    }

    public void insertName(String value) {
        insertText(nameField, value);
    }

    public void clickEmailField() {
        clickElement(emailField);
    }

    public void insertEmail(String value) {
        insertText(emailField, value);
    }

    public void clickMessageField() {
        clickElement(messageField);
    }

    public void insertMessageText(String value) {
        WebElement message = driver.findElement(messageText);
        message.click();
        message.sendKeys(value);
    }

    public void sendButtonClick() {
        clickElement(sendButton);
    }

    public String getMessageTextValue() {
        return driver.findElement(messageText).getAttribute("value");
    }

    public String getErrorMessage() {
        return driver.findElement(nameField).getAttribute("errorMessage");
    }

    public String getSendButtonColor() {
        return driver.findElement(sendButton).getCssValue("background-color");
    }

    public String getSendButtonFont() {
        return driver.findElement(sendButton).getCssValue("font-family");
    }

    public String getSendButtonFontSize() {
        return driver.findElement(sendButton).getCssValue("font-size");
    }

    public String getTitleFontSize() {
        return driver.findElement(titleFontSize).getCssValue("font-size");
    }

    public String getAddressFontWeight() {
        return driver.findElement(addressFontWeight).getCssValue("font-weight");
    }

    public String getAddressNameFontWeight() {
        return driver.findElement(addressNameFontWeight).getCssValue("font-weight");
    }
}