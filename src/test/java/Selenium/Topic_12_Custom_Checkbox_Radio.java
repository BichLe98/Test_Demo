package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic_12_Custom_Checkbox_Radio {
    WebDriver driver;
    JavascriptExecutor jsExecutor;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();

        jsExecutor = (JavascriptExecutor) driver; // Ép kiểu tường minh

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_Custom_Radio_Checkbox() throws InterruptedException {

        driver.get("https://login.ubuntu.com/");

        /* Trường hợp 1: Thẻ input bị che - vẫn dùng để verify được => Failed */
       // By newUserRadio = By.cssSelector("input#id_new_user");


        // Verify
        //        Assert.assertFalse(driver.findElement(newUserRadio).isSelected()); // deselected
        //
        //        if (!driver.findElement(newUserRadio).isSelected()){
        //            driver.findElement(newUserRadio).click(); //Label đnag che lên input
        //        }


        /* Trường hợp 2 : Thẻ label dùng click - ko dùng để verify được => FAILED */
        //        newUserRadio = By.cssSelector("label.new-user");
        //
        //        driver.findElement(newUserRadio).click();
        //
        //        Assert.assertTrue(driver.findElement(newUserRadio).isSelected()); // FAILED

        /* Trường hợp 3 : Thẻ label dùng click -  dùng thẻ input để verify  => PASSED */

        //        By newUserRadioClick = By.cssSelector("label.new-user");
        //        By newUserRadioVerify = By.cssSelector("input#id_new_user");
        //
        //        if (!driver.findElement(newUserRadioClick).isSelected()){
        //            driver.findElement(newUserRadioClick).click(); //Label đnag che lên input
        //        }
        //        Thread.sleep(2000);
        //
        //        Assert.assertTrue(driver.findElement(newUserRadioVerify).isSelected());

        /* Trường hợp 4 : Thẻ input dùng click + verify  => PASSED */
        // Hàm click của Selenium bị li vì nó luôn chẹc clickable của 1 element trước
        // Hàm click của Javascript Executor nó ko quan tâm element có bị che/ ẩn ko => Work Around
        By newUserRadio = By.cssSelector("input#id_new_user");
        By acceptCheckbox = By.cssSelector("input#id_accept_tos");

        if (!driver.findElement(newUserRadio).isSelected()){
            jsExecutor.executeScript("arguments[0].click();", driver.findElement(newUserRadio));
            Thread.sleep(2000);
        }
        Assert.assertTrue(driver.findElement(newUserRadio).isSelected());

        if (!driver.findElement(acceptCheckbox).isSelected()){
            jsExecutor.executeScript("arguments[0].click();", driver.findElement(acceptCheckbox));
            Thread.sleep(2000);
        }
        Assert.assertTrue(driver.findElement(acceptCheckbox).isSelected());

    }

    @Test
    public void TC_02_Google_Docs() throws InterruptedException {
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSfiypnd69zhuDkjKgqvpID9kwO29UCzeCVrGGtbNPZXQok0jA/viewform");
        By quangNamCheckbox = By.xpath("//div[@aria-label='Quảng Nam']");
        // Verify deselected
        Assert.assertEquals(driver.findElement(quangNamCheckbox).getDomAttribute("aria-checked"),"false");
        // click
        driver.findElement(quangNamCheckbox).click();
        Thread.sleep(3000);
        // Verify Selected
        Assert.assertEquals(driver.findElement(quangNamCheckbox).getDomAttribute("aria-checked"),"true");

    }


        @AfterClass
    public void afterClass(){
    driver.quit();
    }
}
