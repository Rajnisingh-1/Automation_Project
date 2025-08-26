package edureka.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    public WebDriver driver;

    By loginLink = By.xpath("//button[text()='Log in']");
    By emailField = By.id("loginFormEmail");
    By passwordField = By.id("loginPassword");
    By loginButton = By.xpath("//button[text()='LOG IN']");
    

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openHomePage() throws InterruptedException {
        driver.get("https://www.edureka.co/");
        Thread.sleep(3000);
    }

    public void clickLoginLink() throws InterruptedException {
        driver.findElement(loginLink).click();
        Thread.sleep(3000);
    }

    public void enterEmail(String email) throws InterruptedException {
        driver.findElement(emailField).sendKeys("rajanisingh2626@gmail.com");
        Thread.sleep(2000);
    }

    public void enterPassword(String password) throws InterruptedException {
        driver.findElement(passwordField).sendKeys("Rajni@123");
        Thread.sleep(2000);
    }

    public void clickLoginButton() throws InterruptedException {
        driver.findElement(loginButton).click();
        Thread.sleep(5000); // wait for login to process
    }
}



