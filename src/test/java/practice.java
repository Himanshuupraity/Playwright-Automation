import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class practice {
    public static void main(String[] args) {
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");
        page.getByText("New user? Signup").click();
        page.locator(".submit-btn");
        PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isDisabled();

//        Locators

//        page.locator("#name").fill("Vivek");
        page.locator("#name").fill(new Faker().name().fullName());

//        page.locator("#email").fill("viku.vrma21@gmail.com");

//        Multiple emails
//        page.locator("#email").fill("automation_"+System.currentTimeMillis()+"@gmail.com");
        page.locator("#email").fill(new Faker().name().firstName()+"_"+new Faker().name().lastName()+"@gmail.com");

        page.getByPlaceholder("Password").fill("Marquis@12");

//        Check Boxes

        page.locator("xpath=//*[@id=\"69577eb8fb4b8faaf9ad27ed\"]").click();
//        page.getByText("Selenium").click();
        PlaywrightAssertions.assertThat(page.locator("xpath=//*[@id=\"69577eb8fb4b8faaf9ad27ed\"]")).isChecked();

        page.locator("input[value='Male']").click();

//        Dropdown

        page.locator("#state").selectOption("Uttar Pradesh");

//        select multiple options

        String hobbies[] = {"Playing","Swimming"};
        page.locator("#hobbies").selectOption(hobbies);

        PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();

        page.locator(".submit-btn").click();

        page.waitForTimeout(5000);

        browser.close();
    }
}
