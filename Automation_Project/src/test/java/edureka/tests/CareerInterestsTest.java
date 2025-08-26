package edureka.tests;
import org.testng.annotations.Test;
import edureka.base.BaseTest;
import edureka.Page.LoginPage;
import edureka.Page.CareerInterestsPage;
import edureka.Page.ProfilePage;

public class CareerInterestsTest extends BaseTest {

    @Test
    public void testCareerInterestsUpdate() throws InterruptedException {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openHomePage();
        loginPage.clickLoginLink();
        loginPage.enterEmail("TestingEdureka@gmail.com");
        loginPage.enterPassword("12345678");
        loginPage.clickLoginButton();

        // Step 2: Go to Career Interests Page
        CareerInterestsPage careerPage = new CareerInterestsPage(driver);
        careerPage.openCareerInterestsPage();

        // Step 3: Fill form
        careerPage.selectJobRole("Software Testing");
        careerPage.selectEmploymentType("Both");
        careerPage.selectCTC("Not applicable");
        careerPage.chooseYes();
        careerPage.enterPreferredCity("Mumbai");
        careerPage.clickSave();

        // Step 4: Logout
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.logout();

        System.out.println("✅ Career Interests test executed successfully!");
    }
}


