package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic_11_Button_Checkbox_Radio {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_Fahasa() {

        driver.get("https://www.fahasa.com/customer/account/create");

        driver.findElement(By.cssSelector("li.popup-login-tab-login")).click();

        By loginbtnBy = By.cssSelector("button.fhs-btn-login");

        // Verify text
        Assert.assertEquals(driver.findElement(loginbtnBy).getText(),"Đăng nhập");

        // Có trạng thái là disable
        Assert.assertFalse(driver.findElement(loginbtnBy).isEnabled());

        // màu nền là xám
        Assert.assertEquals(Color.fromString(driver.findElement(loginbtnBy)
                .getCssValue("background-color")).asHex().toUpperCase(),"#000000");

        driver.findElement(By.cssSelector("input#login_username")).sendKeys("testing@gmail.com");
        driver.findElement(By.cssSelector("input#login_password")).sendKeys("1234567");

        // Cần verify trạng thái enable
        Assert.assertTrue(driver.findElement(loginbtnBy).isEnabled());

        // màu nền là đò
        Assert.assertEquals(Color.fromString(driver.findElement(loginbtnBy)
                .getCssValue("background-color")).asHex().toUpperCase(),"#C92127");

    }
    @Test
    public void TC_02_KendoUI_Checkbox() {
        driver.get("https://demos.telerik.com/kendo-ui/checkbox/index");

        By rearSideCheckboxBy = By.xpath("//label[text()='Rear side airbags']/preceding-sibling::span/input");
        By leadtherTrimCheckboxBy = By.xpath("//label[text()='Leather trim']/preceding-sibling::span/input");
        By dualZoneCheckboxBy = By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");


        // Click chọn rearSide
        if (!driver.findElement(rearSideCheckboxBy).isSelected()) {
            driver.findElement(rearSideCheckboxBy).click();
        }

        // Chọn/ chưa chọn
        Assert.assertTrue(driver.findElement(rearSideCheckboxBy).isSelected());
        Assert.assertTrue(driver.findElement(leadtherTrimCheckboxBy).isSelected());
        Assert.assertFalse(driver.findElement(dualZoneCheckboxBy).isSelected());

        // Disable/ Enable
        Assert.assertTrue(driver.findElement(rearSideCheckboxBy).isEnabled());
        Assert.assertFalse(driver.findElement(leadtherTrimCheckboxBy).isEnabled());
        Assert.assertTrue(driver.findElement(dualZoneCheckboxBy).isEnabled());

        // Click chọn duaZone
        if (!driver.findElement(dualZoneCheckboxBy).isSelected()) {
            driver.findElement(dualZoneCheckboxBy).click();
        }

        Assert.assertTrue(driver.findElement(dualZoneCheckboxBy).isSelected());

    }
    @Test
    public void TC_03_Jotfom_Checkbox() {
        driver.get("https://automationfc.github.io/multiple-fields/");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type ='checkbox']"));

        // Kiểm tra toàn bộ chưa chọn (deselected)
        for (WebElement checkbox : checkboxes){
            Assert.assertFalse(checkbox.isSelected());
        }

        // Chọn hết toàn bộ
        for (WebElement checkbox : checkboxes){
            if (!checkbox.isSelected()){
                checkbox.click();
            }
        }

        // Kiểm tra toàn bộ được chọn rồi (selected)
        for (WebElement checkbox : checkboxes){
            Assert.assertTrue(checkbox.isSelected());
        }
        // Bỏ chọn hết toàn bộ
        for (WebElement checkbox : checkboxes){
            if (checkbox.isSelected()){
                checkbox.click();
            }
        }
        // Chọn 1 checkbox nào đó trong tất cả
        for (WebElement checkbox : checkboxes){
            if (!checkbox.isSelected() && checkbox.getDomProperty("value").equals("Asthma")){
                checkbox.click();
            }
        }
    }
    @Test
    public void TC_04_Radio() {
        driver.get("https://demos.telerik.com/kendo-ui/radiobutton/index");

        By petrol18Radio = By.xpath("//label[text()='1.8 Petrol, 118kW']/preceding-sibling::span/input");
        By petrol14Radio = By.xpath("//label[text()='1.4 Petrol, 92kW']/preceding-sibling::span/input");

        // Chọn
        if (!driver.findElement(petrol18Radio).isSelected()){
        driver.findElement(petrol18Radio).click();
        }

        // Verify
        Assert.assertTrue(driver.findElement(petrol18Radio).isSelected());// Selected
        Assert.assertFalse(driver.findElement(petrol14Radio).isSelected());// Deselected

        // Bỏ chọn (Chọn qua 1 item khác)
        if (!driver.findElement(petrol14Radio).isSelected()){
            driver.findElement(petrol14Radio).click();
        }

        // Verify
        Assert.assertFalse(driver.findElement(petrol18Radio).isSelected());// Deselected
        Assert.assertTrue(driver.findElement(petrol14Radio).isSelected()); // Selected

    }


        @AfterClass
    public void afterClass(){
    driver.quit();
    }
}
