package Playwright;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Playwright_10_Button_Checkbox_Radio {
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
    public void TC_01_Button() {
        page.navigate("https://www.fahasa.com/customer/account/create");
        page.locator("li.popup-login-tab-login").click();
        Locator loginButton = page.locator("button.fhs-btn-login");

        // Verify text
        Assert.assertEquals(loginButton.textContent(),"Đăng nhập");
        assertThat(loginButton).hasText("Đăng nhập");

        // Có trạng thái là disable
        Assert.assertTrue(loginButton.isDisabled());
        assertThat(loginButton).isDisabled();

        Assert.assertFalse(loginButton.isEnabled());// Not recomend
        assertThat(loginButton).not().isEnabled(); // Not recomend

        // màu nền là xám
        assertThat(loginButton).hasCSS("background-color","rgba(0, 0, 0, 0)");

        Assert.assertEquals(rgbToHex((String) loginButton.
                evaluate("el => getComputedStyle(el).backgroundColor")),"#000000");

        page.locator("input#login_username").pressSequentially("testing@gmail.com");
        page.locator("input#login_password").pressSequentially("1234567");


        // Cần verify trạng thái enable
        Assert.assertTrue(loginButton.isEnabled());
        assertThat(loginButton).isEnabled();

        Assert.assertFalse(loginButton.isDisabled());// Not recomend
        assertThat(loginButton).not().isDisabled();// Not recomend

        // màu nền là đò
        assertThat(loginButton).hasCSS("background-color","rgb(201, 33, 39)");

        Assert.assertEquals(rgbToHex((String) loginButton.
                evaluate("el => getComputedStyle(el).backgroundColor")),"#C92127");


    }
    @Test
    public void TC_02_Checkbox() {
        page.navigate("https://demos.telerik.com/kendo-ui/checkbox/index");

        Locator rearSideCheckbox = page.locator("//label[text()='Rear side airbags']/preceding-sibling::span/input");
        Locator leadtherTrimCheckbox = page.locator("//label[text()='Leather trim']/preceding-sibling::span/input");
        Locator dualZoneCheckbox = page.locator("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");

        rearSideCheckbox.check();
        leadtherTrimCheckbox.check();
        dualZoneCheckbox.setChecked(true); // check
        dualZoneCheckbox.setChecked(false); // Uncheck

        Assert.assertTrue(rearSideCheckbox.isChecked()); // Check
        Assert.assertTrue(leadtherTrimCheckbox.isChecked()); // Check
        Assert.assertFalse(dualZoneCheckbox.isChecked()); // Uncheck

        assertThat(rearSideCheckbox).isChecked();
        assertThat(leadtherTrimCheckbox).isChecked();
        assertThat(dualZoneCheckbox).not().isChecked(); // Uncheck

    }
    @Test
    public void TC_03_Jotfom_Checkbox() {
        page.navigate("https://automationfc.github.io/multiple-fields/");

        List<Locator> checkboxes = page.locator("input[type ='checkbox']").all();

        // Kiểm tra toàn bộ chưa chọn (deselected)
        for (Locator checkbox : checkboxes){
            Assert.assertFalse(checkbox.isChecked());
            assertThat(checkbox).not().isChecked();
        }

        // Chọn hết toàn bộ
        for (Locator checkbox : checkboxes){
            checkbox.check();
        }

        // Kiểm tra toàn bộ được chọn rồi (selected)
        for (Locator checkbox : checkboxes){
            Assert.assertTrue(checkbox.isChecked());
            assertThat(checkbox).isChecked();

        }
        // Bỏ chọn hết toàn bộ
        for (Locator checkbox : checkboxes){

            checkbox.uncheck();
        }
        // Chọn 1 checkbox nào đó trong tất cả
        for (Locator checkbox : checkboxes){
            if (!checkbox.isChecked() && checkbox.getAttribute("value").startsWith("Asthma")){
                checkbox.setChecked(true);
            }
        }

    }
    @Test
    public void TC_04_Radio() {
        page.navigate("https://demos.telerik.com/kendo-ui/radiobutton/index");

        Locator petrol18 = page.locator("//label[text()='1.8 Petrol, 118kW']/preceding-sibling::span/input");
        Locator petrol14 = page.locator("//label[text()='1.4 Petrol, 92kW']/preceding-sibling::span/input");

        // Chọn
        petrol18.check();

        // Verify
        Assert.assertTrue(petrol18.isChecked());// Selected
        Assert.assertFalse(petrol14.isChecked());// Deselected

        // Bỏ chọn (Chọn qua 1 item khác)
        petrol14.setChecked(true);

        // Verify
        Assert.assertFalse(petrol18.isChecked());// Deselected
        Assert.assertTrue(petrol14.isChecked()); // Selected

    }
    @Test
    public void TC_05_Custom_Checkbox_Radio() throws InterruptedException {
        page.navigate("https://login.ubuntu.com/");

        Locator newUserRadio = page.locator("input#id_new_user");
        Locator acceptCheckbox = page.locator("input#id_accept_tos");

        if (!newUserRadio.isChecked()) {
            newUserRadio.dispatchEvent("click");
            //newUserRadio.evaluate("el => el.click()");
        }

        Assert.assertTrue(newUserRadio.isChecked());
        assertThat(newUserRadio).isChecked();

        if (!acceptCheckbox.isChecked()) {
            acceptCheckbox.evaluate("el => el.click()");
        }
        Thread.sleep(10000);

        Assert.assertTrue(acceptCheckbox.isChecked());
        assertThat(acceptCheckbox).isChecked();
    }



        private String rgbToHex(String rgb) {
        String[] p = rgb.replaceAll("[^0-9,]","").split(",");
        return String.format("#%02X%02X%02X", Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]));
    }



    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }
}
