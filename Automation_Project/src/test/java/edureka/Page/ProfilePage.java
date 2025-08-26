package edureka.Page;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {

    public WebDriver driver;

    // Locators
    By profileMenu = By.cssSelector("div.loginsignoutnav_user_name_img_2ooq1");
    By myProfileLink = By.xpath("//a[text()='My Profile']");
    By editButton = By.id("personal_details");
    By nameField = By.xpath("//input[@placeholder='Name']");
    By saveButton = By.xpath("//button[@type='submit']");
    By logoutLink = By.linkText("Log Out");

    // Constructor
    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void openProfile() throws InterruptedException {
        driver.findElement(profileMenu).click();
        Thread.sleep(2000);
        driver.findElement(myProfileLink).click();
        Thread.sleep(4000);
    }

    public void editName(String newName) throws InterruptedException {
        driver.findElement(editButton).click();
        Thread.sleep(2000);
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(newName);
        Thread.sleep(2000);
        driver.findElement(saveButton).click();
        Thread.sleep(3000);
    }

    public void logout() throws InterruptedException {
        driver.findElement(profileMenu).click();
        Thread.sleep(2000);
        driver.findElement(logoutLink).click();
        Thread.sleep(3000);
    }
}



