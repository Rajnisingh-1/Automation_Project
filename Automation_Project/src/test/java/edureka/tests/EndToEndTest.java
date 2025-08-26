package edureka.tests;
import org.testng.annotations.Test;
import edureka.base.BaseTest;
import edureka.Page.LoginPage;
import edureka.Page.ProfilePage;
import edureka.Page.CareerInterestsPage;

public class EndToEndTest extends BaseTest {

    @Test
    public void testEndToEndFlow() throws InterruptedException {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openHomePage();
        loginPage.clickLoginLink();
        loginPage.enterEmail("rajanisingh2626@gmail.com");
        loginPage.enterPassword("Rajni@123");
        loginPage.clickLoginButton();

        // Step 2: Update Profile
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.openProfile();
        profilePage.editName("Edureka Automation User");

        // Step 3: Update Career Interests
        CareerInterestsPage careerPage = new CareerInterestsPage(driver);
        careerPage.openCareerInterestsPage();
        careerPage.selectJobRole("Software Testing");
        careerPage.selectEmploymentType("Both");
        careerPage.selectCTC("Not applicable");
        careerPage.chooseYes();
        careerPage.enterPreferredCity("Bangalore");
        careerPage.clickSave();

        // Step 4: Logout
        profilePage.logout();

        System.out.println("✅ End-to-End test executed successfully!");
    }
}



