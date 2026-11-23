package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic_10_Custom_Dropdown {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_JQuery() throws InterruptedException {

        driver.get("https://jqueryui.com/resources/demos/selectmenu/default.html");

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Fast");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).getText(),"Fast");
       // Assert.assertEquals(driver.findElements(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).get(0).getText(),"Fast");

        // 2
       // Assert.assertTrue(driver.findElement(By.xpath("//span[@id='speed-button']/span[text()='Faster']")).isDisplayed());

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Slow");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).getText(),"Slow");

        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Faster");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).getText(),"Faster");

    }
    @Test
    public void TC_02_ReactJS() throws InterruptedException {

        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-selection/");

        selectDropdownItem("div.dropdown","div.item>span.text","Stevie Feliciano");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"Stevie Feliciano");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Jenny Hess");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"Jenny Hess");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Matt");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"Matt");
        Thread.sleep(2000);

    }
    @Test
    public void TC_03_VueJS() throws InterruptedException {

        driver.get("https://mikerodham.github.io/vue-dropdowns/");

        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Third Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(),"Third Option");
        Thread.sleep(2000);

        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","First Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(),"First Option");
        Thread.sleep(2000);

        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Second Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(),"Second Option");
        Thread.sleep(2000);

    }
    @Test
    public void TC_04_Editable() throws InterruptedException {

        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");

        editDropdownItem("input.search","div.item>span.text","Argentina");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"Argentina");
        Thread.sleep(2000);

        editDropdownItem("input.search","div.item>span.text","Algeria");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"Algeria");
        Thread.sleep(2000);

        editDropdownItem("input.search","div.item>span.text","American Samoa");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(),"American Samoa");
        Thread.sleep(2000);

    }
    @Test
    public void TC_05_Editable_FinPeace() throws InterruptedException {

        driver.get("https://sps.finpeace.vn/tools/sktccn");

        editDropdownItem("input#job_id","div.ant-select-item-option-content","Công nghệ thông tin");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='job_id']/parent::span/following-sibling::span[@class='ant-select-selection-item']")).getText(),"Công nghệ thông tin");
        Thread.sleep(2000);

        editDropdownItem("input#job_id","div.ant-select-item-option-content","Ngân hàng");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='job_id']/parent::span/following-sibling::span[@class='ant-select-selection-item']")).getText(),"Ngân hàng");
        Thread.sleep(2000);

    }


    private void selectDropdownItem(String parentLocator, String childLocator, String textItem) throws InterruptedException {
        driver.findElement(By.cssSelector(parentLocator)).click();
        Thread.sleep(500);

        List<WebElement> listItem = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));

        for (WebElement item : listItem){

            if (item.getText().equals(textItem)){
                item.click();
                break;
            }

        }
    }


    private void editDropdownItem(String parentLocator, String childLocator, String textItem) throws InterruptedException {
        driver.findElement(By.cssSelector(parentLocator)).clear();
        driver.findElement(By.cssSelector(parentLocator)).sendKeys(textItem);
        Thread.sleep(500);

        List<WebElement> listItem = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));

        for (WebElement item : listItem){

            if (item.getText().equals(textItem)){
                item.click();
                break;
            }

        }
    }

    public void selectDropdown(){
        driver.get("https://jqueryui.com/resources/demos/selectmenu/default.html");

        // 1- Click vào dropdown
        driver.findElement(By.cssSelector("span#speed-button")).click();

        // 2- Chờ cho tất cả các item được load ra
        // I-Bắt ược locator nào đại diện cho tất cả các item
        // II- Bắt đến thẻ nào chứa text của item
        //ul#speed-menu div.ui-menu-item-wrapper
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(By.cssSelector("ul#speed-menu div.ui-menu-item-wrapper")));

        // 3- Duyệt qua hết tất cả các item
        List<WebElement> listItem = driver.findElements(By.cssSelector("ul#speed-menu div.ui-menu-item-wrapper"));

        for (WebElement item : listItem){
            // 4- Kểm tra label text nếu đứng thì click chọn/ nếu ko đúng thì duyệt tiếp

            String itemText = item.getText();
            System.out.println(itemText);

            if (itemText.equals("Fast")){
                item.click();
                break;
            }

        }

    }

    @AfterClass
    public void afterClass(){
    driver.quit();
    }
}
