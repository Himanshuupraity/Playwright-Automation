import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class testngtest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    // ✅ Test Case 1: Verify login page title
    @Test(priority = 1)
    public void verifyLoginPageTitle() {
        page.navigate("https://ga-frontend-v2.vercel.app/login");
        PlaywrightAssertions.assertThat(page).hasTitle("Green Assist");
    }

    // ✅ Test Case 2: Valid login
    @Test(priority = 2)
    public void validLoginTest() {
        page.locator("id=email").fill("bishakh@cosx.ai");
        page.locator("id=password").fill("Ul1ciqUE/nHewo");
        page.getByText("Log in").click();

        // Example assertion after login
//        PlaywrightAssertions.assertThat(page)
//                .hasURL("**/dashboard**");
    }

    // ❌ Test Case 3: Invalid login
    @Test(priority = 3)
    public void invalidLoginTest() {
        page.navigate("https://ga-frontend-v2.vercel.app/login");

        page.locator("id=email").fill("wrong@email.com");
        page.locator("id=password").fill("wrongpassword");
        page.getByText("Log in").click();

        // Verify error message
        PlaywrightAssertions.assertThat(
                page.locator("text=Invalid credentials")
        ).isVisible();
    }

    @AfterClass
    public void teardown() {
        page.close();
        browser.close();
        playwright.close();
    }
}
