package Playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.SelectOption;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Playwright_08_Default_Dropdown {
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
    public void TC_01_Sauce() {
        page.navigate("https://www.saucedemo.com/");

        page.locator("input#user-name").fill("standard_user");
        page.locator("input#password").fill("secret_sauce");
        page.locator("input#login-button").click();

        Locator productDropdown = page.locator("select.product_sort_container");

        // Value or Text
        productDropdown.selectOption("za");
        Assert.assertEquals(productDropdown.inputValue(),"za");
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (Z to A)");

        // Value or Text
        productDropdown.selectOption("Price (low to high)");
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Price (low to high)");

        // Index
        productDropdown.selectOption(new SelectOption().setIndex(0));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");

        // Value
        productDropdown.selectOption(new SelectOption().setValue("za"));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (Z to A)");

        // lable Text
        productDropdown.selectOption(new SelectOption().setLabel("Price (low to high)"));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Price (low to high)");

        // Is mutiple
        Assert.assertNull(productDropdown.getAttribute("multiple"));// Recommend
        System.out.println("Dropdown is multiple = " + productDropdown.getAttribute("multiple"));
        Assert.assertEquals(productDropdown.getAttribute("multiple"),null);
        PlaywrightAssertions.assertThat(productDropdown).not().hasAttribute("mutiple","mutiple");// Not Recommend

        // Number of option
        Locator productDropdownOptions = productDropdown.locator("option");
        System.out.println("Dropdown option = " + productDropdownOptions.count());
        Assert.assertEquals(productDropdownOptions.count(),4);
        PlaywrightAssertions.assertThat(productDropdownOptions).hasCount(4);


    }



    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }
}
