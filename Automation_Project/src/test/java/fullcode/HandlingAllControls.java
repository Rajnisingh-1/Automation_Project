package fullcode;/*

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HandlingAllControls {

	WebDriver driver;
	WebDriverWait wait;

	@BeforeTest
	public void setup() {
		// Set ChromeDriver path
		System.setProperty("webdriver.chrome.driver",
				"C:\\Selenium-java-edureka\\chromedriver_win32\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Explicit wait object
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	@Test(priority = 0)
	public void edurekaProfile() throws InterruptedException {
		driver.get("https://www.edureka.co/");

		// Click Login
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log In"))).click();

		// Enter Email
		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("si_popup_email")));
		emailField.sendKeys("TestingEdureka@gmail.com");

		// Enter Password
		WebElement passwordField = driver.findElement(By.id("si_popup_passwd"));
		passwordField.sendKeys("12345678");

		// Click Login Button
		driver.findElement(By.xpath("//button[text()='Login']")).click();

		// Navigate to Profile
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@class='img30']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='My Profile']"))).click();

		// Navigate directly to Career Interests Page
		driver.navigate().to("https://learning.edureka.co/onboarding/careerinterests");

	}
}*/



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HandlingAllControls {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver(); // Selenium Manager auto-handles drivers
        driver.manage().window().maximize();

        // Explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    @Test(priority = 0)
    public void edurekaProfile() throws InterruptedException {
        driver.get("https://www.edureka.co/");
Thread.sleep(2000);
        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("log in"))).click();

        // Enter Email
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("si_popup_email")));
        emailField.sendKeys("TestingEdureka@gmail.com");

        // Enter Password
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("si_popup_passwd")));
        passwordField.sendKeys("12345678");

        // Click Login Button
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Login']"))).click();

        // Navigate to Profile
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@class='img30']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='My Profile']"))).click();

        // Navigate directly to Career Interests Page
        driver.navigate().to("https://learning.edureka.co/onboarding/careerinterests");
    }

   /* @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }*/
}
