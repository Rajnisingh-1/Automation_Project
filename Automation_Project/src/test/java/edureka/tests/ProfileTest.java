package edureka.tests;
import org.testng.annotations.Test;
import edureka.base.BaseTest;
import edureka.Page.LoginPage;
import edureka.Page.ProfilePage;

public class ProfileTest extends BaseTest {

    @Test
    public void testProfileUpdate() throws InterruptedException {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openHomePage();
        loginPage.clickLoginLink();
        loginPage.enterEmail("rajanisingh2626@gmail.com");
        loginPage.enterPassword("Rajni@123");
        loginPage.clickLoginButton();

        // Step 2: Go to Profile
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.openProfile();

        // Step 3: Edit name
        profilePage.editName("Edureka Updated");

        // Step 4: Logout
        profilePage.logout();

        System.out.println("✅ Profile test executed successfully!");
    }

	public static void main(String[] args) {
		
	}
}





