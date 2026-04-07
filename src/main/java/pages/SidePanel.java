package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SidePanel extends BasePage {

    private By menuIcon = By.xpath("//*[@id=\"root\"]/div/div/header/div/button");
    private By eventButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/ul/li[2]/div");
    private By loginButton = By.xpath("//*[@id='root']/div/div/div/div/div/ul/li[4]/div/div[2]/span");
    private By plusButton = By.xpath("//*[@id=\"root\"]/div/div[2]/button");
    private By addEventButton = By.xpath("//*[@id=\"SpeedDial-actions\"]/button");
    private By homeButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/ul/li[1]/div/div[1]");
    private By contactButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/ul/li[3]/div/div[2]/span");
    private By arrowButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/div/button");
    private By eventCard = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/ul/li[1]");
    private By backButton = By.xpath("//button[contains(., 'Back')]");
    private By eventVisibility = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/ul/li[1]/img");
    private By logoutButton = By.xpath("//*[@id=\"root\"]/div/div[1]/div/div/ul/li/div/div[2]/span");
    private By deleteButton = By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/div[1]/div[1]/div[1]/button");
    private By editButton = By.xpath("//*[text()='Edit']");

    public SidePanel(WebDriver driver) {
        super(driver);
    }

    public void clickMenuIcon() {
        clickElement(menuIcon);

    }

    public void clickLoginButton() {
        clickElement(loginButton);
    }

    public void hoverPlusSign() {
        hoverElement(plusButton);
    }

    public void clickAddEventButton() {
        clickElement(addEventButton);
    }

    public void homeButton() {
        clickElement(homeButton);
    }

    public boolean isHomeButtonVisible() {
        return driver.findElement(homeButton).isDisplayed();
    }

    public void eventButton() {
        clickElement(eventButton);
    }

    public boolean isEventButtonVisible() {
        return driver.findElement(eventButton).isDisplayed();
    }

    public void clickContactButton() {
        clickElement(contactButton);
    }

    public boolean isContactButtonVisible() {
        return driver.findElement(contactButton).isDisplayed();
    }

    public void loginButton() {
        clickElement(loginButton);
    }

    public boolean isLoginButtonVisible() {
        return driver.findElements(loginButton).size() > 0;
    }

    public void clickArrowButton() {
        clickElement(arrowButton);
    }

    public boolean isMenuClosed() {
        return driver.findElement(arrowButton).isDisplayed();
    }

    public void clickEventButton() {
        clickElement(eventButton);
    }

    public void clickEventCard() {
        clickElement(eventCard);
    }

    public void clickBackButton() {
        clickElement(backButton);
    }

    public boolean isEventVisible(String eventTitle) {
        return driver.findElements(By.xpath("//*[@id=\"root\"]/div/div[1]/main/div[2]/ul/li[4]/div/div/div[1]")).isEmpty();
    }

    public void clickLogoutButton() {
        clickElement(logoutButton);
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElements(logoutButton).size() > 0;
    }

    public boolean isAddEventButtonVisible() {
        return driver.findElements(addEventButton).size() > 0 &&
           driver.findElement(addEventButton).isDisplayed();

    }

    public boolean isDeleteButtonVisible() {
        return driver.findElements(deleteButton).size() > 0;
    }

    public boolean isEditButtonVisible() {
        return driver.findElements(editButton).size() > 0;

}
}