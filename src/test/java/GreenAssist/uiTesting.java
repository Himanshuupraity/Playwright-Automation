package GreenAssist;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class uiTesting{

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeTest
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1366, 768)
        );

        page = context.newPage();
    }

    @Test
    public void testHomepageVisuals() {
        page.navigate(
                "https://www.google.com",
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.NETWORKIDLE)
        );

        // Full page screenshot
        page.screenshot(
                new Page.ScreenshotOptions()
                        .setPath(Paths.get("screenshots/homepage.png"))
                        .setFullPage(true)
        );

        // Body-only screenshot
        page.locator("body").screenshot(
                new Locator.ScreenshotOptions()
                        .setPath(Paths.get("screenshots/body-view.png"))
        );
    }

    @AfterTest
    public void tearDown() {
        page.close();
        context.close();
        browser.close();
        playwright.close();
    }
}
