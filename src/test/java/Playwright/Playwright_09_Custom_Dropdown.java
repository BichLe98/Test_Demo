package Playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.SelectOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Playwright_09_Custom_Dropdown {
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
    public void TC_01_JQuery() throws InterruptedException {
        page.navigate("https://jqueryui.com/resources/demos/selectmenu/default.html");

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Fast");
        Assert.assertEquals(page.locator("span#speed-button>span.ui-selectmenu-text").textContent(),"Fast");
        assertThat(page.locator("span#speed-button>span.ui-selectmenu-text")).hasText("Fast");
        Thread.sleep(2000);

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Slow");
        Assert.assertEquals(page.locator("span#speed-button>span.ui-selectmenu-text").textContent(),"Slow");
        assertThat(page.locator("span#speed-button>span.ui-selectmenu-text")).hasText("Slow");
        Thread.sleep(2000);

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Faster");
        Assert.assertEquals(page.locator("span#speed-button>span.ui-selectmenu-text").textContent(),"Faster");
        assertThat(page.locator("span#speed-button>span.ui-selectmenu-text")).hasText("Faster");
        Thread.sleep(2000);


    }
    @Test
    public void TC_02_ReactJS() throws InterruptedException {
        page.navigate("https://react.semantic-ui.com/maximize/dropdown-example-selection/");

        selectDropdownItem("div.dropdown","div.item>span.text","Stevie Feliciano");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"Stevie Feliciano");
        assertThat(page.locator("div.divider.text")).hasText("Stevie Feliciano");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Jenny Hess");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"Jenny Hess");
        assertThat(page.locator("div.divider.text")).hasText("Jenny Hess");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Matt");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"Matt");
        assertThat(page.locator("div.divider.text")).hasText("Matt");
        Thread.sleep(2000);


    }
    @Test
    public void TC_03_VueJS() throws InterruptedException {
        page.navigate("https://mikerodham.github.io/vue-dropdowns/");

        editDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Third Option");
        Assert.assertEquals(page.locator("li.dropdown-toggle").textContent(),"Third Option");
        assertThat(page.locator("li.dropdown-toggle")).hasText("Third Option");
        Thread.sleep(2000);

        editDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","First Option");
        Assert.assertEquals(page.locator("li.dropdown-toggle").textContent(),"First Option");
        assertThat(page.locator("li.dropdown-toggle")).hasText("First Option");
        Thread.sleep(2000);

        editDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Second Option");
        Assert.assertEquals(page.locator("li.dropdown-toggle").textContent(),"Second Option");
        assertThat(page.locator("li.dropdown-toggle")).hasText("Second Option");
        Thread.sleep(2000);


    }
    @Test
    public void TC_04_Editable() throws InterruptedException {
        page.navigate("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");

        editDropdownItem("input.search","div.item>span.text","Argentina");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"Argentina");
        Thread.sleep(2000);

        editDropdownItem("input.search","div.item>span.text","American Samoa");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"American Samoa");

        Thread.sleep(2000);

        editDropdownItem("input.search","div.item>span.text","Algeria");
        Assert.assertEquals(page.locator("div.divider.text").textContent(),"Algeria");
        Thread.sleep(2000);


    }
    @Test
    public void TC_05_Editable_FinPeace() throws InterruptedException {
        page.navigate("https://sps.finpeace.vn/tools/sktccn");

        editDropdownItem("input#job_id","div.ant-select-item-option-content","Công nghệ thông tin");
        Assert.assertEquals(page.locator("//input[@id='job_id']/parent::span/following-sibling::span[@class='ant-select-selection-item']").textContent(),"Công nghệ thông tin");
        Thread.sleep(2000);



    }
    private void selectDropdownItem(String parentLocator, String childLocator, String textItem) throws InterruptedException {
        page.locator(parentLocator).click();
        Thread.sleep(500);

        page.locator(childLocator).getByText(textItem,new Locator.GetByTextOptions().setExact(true)).click();
    }

    private void editDropdownItem(String parentLocator, String childLocator, String textItem) throws InterruptedException {
        page.locator(parentLocator).fill(textItem);

        page.locator(childLocator).getByText(textItem,new Locator.GetByTextOptions().setExact(true)).click();
    }



    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }
}
