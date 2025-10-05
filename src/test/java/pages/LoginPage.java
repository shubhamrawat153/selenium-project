package pages;





import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Base;

public class LoginPage extends Base {

    // Locators
    private By usernameField = By.id("email");
    private By passwordField = By.id("password");
    private By loginBtn = By.xpath("//button[@form='auth-standard-login-form']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver); // pass driver to BasePage
    }

    // Page-specific actions using BasePage methods
    public void enterUsername(String username) {
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginBtn);
    }

    public String getLoginPageTitle() {
        return getPageTitle();
    }
}
