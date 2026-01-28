package GreenAssist;

import com.github.romankh3.image.comparison.model.ImageComparisonResult;
import com.github.romankh3.image.comparison.model.ImageComparisonState;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

import com.github.romankh3.image.comparison.ImageComparison;
//import com.github.romankh3.image.comparison.ImageComparisonResult;
//import com.github.romankh3.image.comparison.ImageComparisonState;

public class UiFigmaVisualTest {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeTest
    public void setup() throws Exception {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));

        // IMPORTANT: Match Figma frame size (change these to your Figma frame size)
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1440, 900));
        page = context.newPage();

        // Create output folders
        Files.createDirectories(Paths.get("screenshots/actual"));
        Files.createDirectories(Paths.get("screenshots/diff"));
    }

    @Test
    public void dashboardMatchesFigma() throws Exception {
        // 1) Navigate to your page (login first if needed)
        page.navigate("https://ga-frontend-v2.vercel.app/login",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));

        // Login (adjust selectors/text if needed)
        page.locator("id=email").fill("bishakh@cosx.ai");
        page.locator("id=password").fill("Ul1ciqUE/nHewo");
        page.getByText("Log in", new Page.GetByTextOptions().setExact(true)).click();

        // Go to dashboard and wait
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // 2) Take "actual" screenshot from website
        Path actualPath = Paths.get("src/test/Resource/Figma/KPIpage.png");
        page.screenshot(new Page.ScreenshotOptions().setPath(actualPath).setFullPage(true));

        // 3) Load baseline (exported from Figma)
        File expectedFile = new File("src/test/Resources/Figma/dashboard.png");
        Assert.assertTrue(expectedFile.exists(),
                "Missing Figma baseline: " + expectedFile.getPath());

        BufferedImage expected = ImageIO.read(expectedFile);
        BufferedImage actual = ImageIO.read(actualPath.toFile());

        // 4) Diff and write diff image
        File diffFile = new File("screenshots/diff/dashboard-diff.png");
        ImageComparison comparison = new ImageComparison(expected, actual);
        comparison.setDestination(diffFile);

        ImageComparisonResult result = comparison.compareImages();

        // 5) Pass/fail condition
        // If you want tolerance, we can add it (see note below)
        Assert.assertEquals(result.getImageComparisonState(), ImageComparisonState.MATCH,
                "UI does not match Figma. See diff: " + diffFile.getPath());
    }

    @AfterTest
    public void tearDown() {
        page.close();
        context.close();
        browser.close();
        playwright.close();
    }
}
