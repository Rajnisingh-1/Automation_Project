package edureka.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class CareerInterestsPage {

    public WebDriver driver;

    // Locators
    By jobRoleDropdown = By.xpath("//select[@name='interestedJob']");
    By employmentTypeDropdown = By.xpath("//select[@name='elementType']");
    By ctcDropdown = By.xpath("//select[@name='lastDrawnSalary']");
    By yesOption = By.xpath("//label[contains(text(),'Yes')]");
    By preferredCity = By.name("preferredCity");
    By saveButton = By.xpath("//button[@type='submit']");

    // Constructor
    public CareerInterestsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void openCareerInterestsPage() throws InterruptedException {
        driver.navigate().to("https://learning.edureka.co/onboarding/careerinterests");
        Thread.sleep(3000);
    }

    public void selectJobRole(String role) throws InterruptedException {
        Select dropdown = new Select(driver.findElement(jobRoleDropdown));
        dropdown.selectByVisibleText(role);
        Thread.sleep(2000);
    }

    public void selectEmploymentType(String type) throws InterruptedException {
        Select dropdown = new Select(driver.findElement(employmentTypeDropdown));
        dropdown.selectByVisibleText(type);
        Thread.sleep(2000);
    }

    public void selectCTC(String ctc) throws InterruptedException {
        Select dropdown = new Select(driver.findElement(ctcDropdown));
        dropdown.selectByVisibleText(ctc);
        Thread.sleep(2000);
    }

    public void chooseYes() throws InterruptedException {
        driver.findElement(yesOption).click();
        Thread.sleep(2000);
    }

    public void enterPreferredCity(String city) throws InterruptedException {
        driver.findElement(preferredCity).sendKeys(city);
        Thread.sleep(2000);
    }

    public void clickSave() throws InterruptedException {
        driver.findElement(saveButton).click();
        Thread.sleep(3000);
    }
}




