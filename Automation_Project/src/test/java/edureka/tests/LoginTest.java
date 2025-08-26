package edureka.tests;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import edureka.base.BaseTest;
import edureka.Page.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openHomePage();
        loginPage.clickLoginLink();
        loginPage.enterEmail("rajanisingh2626@gmail.com");
        loginPage.enterPassword("Rajni@123");
        loginPage.clickLoginButton();

        System.out.println("✅ Login test executed successfully!");
    }
}


