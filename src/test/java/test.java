import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class test {
//    public static void main(String[] args) {
//        try (Playwright playwright = Playwright.create()) {
//
//            Browser browser = playwright.chromium().launch(
//                    new BrowserType.LaunchOptions().setHeadless(false)
//            );
//
//            Page page = browser.newPage();
//            page.navigate("https://ga-frontend-v2.vercel.app/login");
//
//            page.close();
//            browser.close();
//        }
//        // JVM exits cleanly here
//    }
//}




    public static void main(String[] args) {
        Browser browser = null;
        Page page = null;
        Playwright playwright= null;

        try {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            page = browser.newPage();
            page.navigate("https://ga-frontend-v2.vercel.app/login");
            String title = page.title();
            PlaywrightAssertions.assertThat(page).hasTitle("Green Assist");

            page.locator("id=email").fill("bishakh@cosx.ai");
            page.locator("id=password").fill("Ul1ciqUE/nHewo");
            page.getByText("log in").click();
            page.waitForTimeout(3000);

        }
        finally {

        page.close();
        browser.close();
        playwright.close();
        }
    }
}
