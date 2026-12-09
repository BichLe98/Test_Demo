package Playwright;

import com.microsoft.playwright.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Playwright_11_Alert {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void beforeClass() {
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
    }

    @Test
    public void TC_01_TechPanda() throws InterruptedException {
        page.navigate("https://live.techpanda.org/index.php/");

        page.locator("//a[text()='Mobile']").click();

        page.locator("a[title='Xperia']~div>div.actions a.link-compare").click();
        Assert.assertTrue(page.locator("//span[text()='The product Sony Xperia has been added to comparison list.']").isVisible());

        page.locator("a[title='IPhone']~div>div.actions a.link-compare").click();
        Assert.assertTrue(page.locator("//span[text()='The product IPhone has been added to comparison list.']").isVisible());

        page.locator("a[title='Samsung Galaxy']~div>div.actions a.link-compare").click();
        Assert.assertTrue(page.locator("//span[text()='The product Samsung Galaxy has been added to comparison list.']").isVisible());

        // Viết code xử lý alert trước rồi mới click cho alert xuất hiện sau
        page.onDialog(dialog -> {
            // Verify là Alert Confirm
            Assert.assertEquals(dialog.type(),"confirm");

            // Verify message
            Assert.assertEquals(dialog.message(),"Are you sure you would like to remove all products from your comparison?");

            // Accept Alert
            dialog.accept();
        });

        page.locator("//a[text()='Clear All']").click();
        Thread.sleep(3000);

        Assert.assertTrue(page.locator("//span[text()='The comparison list was cleared.']").isVisible());

    }
    @Test
    public void TC_02_Github() {
        page.navigate("https://automationfc.github.io/basic-form/index.html");
        String text = "Automation";

        page.onDialog(dialog -> {
            Assert.assertEquals(dialog.message(),"I am a JS prompt");
            dialog.accept(text);

        });
        page.locator("//button[text()='Click for JS Prompt']").click();

        Assert.assertEquals(page.locator("p#result").textContent(),"You entered: " + text);

    }
    @Test
    public void TC_03_Authen_Alert() {

        page.navigate("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        Assert.assertTrue(page.locator("//div[@class='example']/p[contains(text(),'Congratulations! You must have the proper credentials.')]")
                .isVisible());
    }


    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }
}
