package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateUserLoginPage extends BasePage {

    private By formTitle = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/div[1]");
    private By emailTextBox = By.name("email");
    private By passwordTextBox = By.name("password");
    private By goButton = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/div[4]/div[1]/button");
    private By changeStateButton = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/div[4]/div[2]/button");
    private By loginButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/ul/li[4]/div/div[2]/span");
    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By firstErrorMessage = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/ul/li");
    private By formValidationErrorMessage = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/span");
    private By secondErrorMessagePass = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/ul/li[2]");
    private By goButtonColor = By.cssSelector("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/div[4]/div[1]/button");
    private By createUserLoginButtonColor = By.xpath("//*[@id=\"root\"]/div/div/main/div[2]/div/div/form/div/div[4]/div[2]/button");


    public CreateUserLoginPage(WebDriver driver) {
        super(driver);
    }

    public String getTitleText() {
        return getTextFromElement(formTitle);
    }

    public void insertEmail(String value) {
        insertText(emailTextBox, value);
    }

    public void insertPassword(String value) {
        insertText(passwordTextBox, value);
    }

    public void clickGoButton() {
        clickElement(goButton);
    }

    public String getGoButtonColor() {
        return driver.findElement(goButton).getCssValue("background-color");
    }

    public String getCreateUserLoginButtonColor() {
        return driver.findElement(createUserLoginButtonColor).getCssValue("background-color");
    }

    public void clickChangeStateButton() {
        clickElement(changeStateButton);
    }

    public void clickLoginButton() {
        clickElement(loginButton);
    }

    public void clickEmailField() {
        clickElement(emailField);
    }

    public void clickPasswordField() {
        clickElement(passwordField);
    }

    public String getFirstErrorMessage() {
        return getTextFromElement(firstErrorMessage);
    }

    public String getFormValidationErrorMessage() {
        return getTextFromElement(formValidationErrorMessage);
    }

    public String getSecondErrorMessagePass() {
        return getTextFromElement(secondErrorMessagePass);
    }

}