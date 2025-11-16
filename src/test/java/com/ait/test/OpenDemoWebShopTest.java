package com.ait.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class OpenDemoWebShopTest {



    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();

    }

    @Test
    public void openDemoWebShopPageTest() {
        System.out.println("Google opened");

    }

    @AfterMethod(enabled = false)
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void findElementByTagNameTest() {
        WebElement title2 = driver.findElement(By.tagName("h2"));
        System.out.println(title2.getText());

        WebElement link = driver.findElement(By.tagName("a"));
        System.out.println(link.getText());

        WebElement label = driver.findElement(By.tagName("label"));
        System.out.println(label.getText());

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println(links.size());

        List<WebElement> labeles = driver.findElements(By.tagName("label"));
        System.out.println(labeles.size());
    }

    @Test
    public void findElementByCssSelectorReal() {
        driver.findElement(By.cssSelector(".header-logo > a > img"));
        driver.findElement(By.cssSelector(".list li"));

    }
    @Test
    public void findElementById() {
        WebElement search = driver.findElement(By.id("small-searchterms"));
        System.out.println(search.getDomAttribute("id"));
    }
    @Test
    public void findElementByClassName() {
        WebElement login = driver.findElement(By.className("ico-login"));
        System.out.println(login.getText());

        WebElement register = driver.findElement(By.className("ico-register"));
        System.out.println(register.getText());
        System.out.println(register.getDomAttribute("class"));
    }
    @Test
    public void findElementByLinkText() {
        WebElement computers = driver.findElement(By.linkText("Computers"));
        System.out.println(computers.getText());

        WebElement electronics = driver.findElement(By.linkText("Electronics"));
        System.out.println(electronics.getText());
    }
    @Test
    public void findElementByPartialLinkText() {
        WebElement wishlist = driver.findElement(By.partialLinkText("Wish"));
        System.out.println(wishlist.getText());
    }
    @Test
    public void findElementByCssSelector() {
        driver.findElement(By.cssSelector(".header-logo > a > img"));

        driver.findElement(By.cssSelector(".top-menu > li:nth-child(1)"));
        driver.findElement(By.cssSelector(".top-menu > li:nth-child(2)"));
        driver.findElement(By.cssSelector(".top-menu > li:nth-child(3)"));

        driver.findElement(By.cssSelector("#small-searchterms"));

        driver.findElement(By.cssSelector(".search-box-button"));

        driver.findElement(By.cssSelector(".ico-login"));
        driver.findElement(By.cssSelector(".ico-register"));
        driver.findElement(By.cssSelector(".ico-wishlist"));
        driver.findElement(By.cssSelector(".ico-cart"));

        driver.findElement(By.cssSelector(".product-item"));
        driver.findElement(By.cssSelector(".product-item .product-box-add-to-cart-button"));

        driver.findElement(By.cssSelector("a.ico-register[href='/register']"));
    }
    @Test
    public void findElementByCssSelectorSpecial() {
        WebElement loginContains = driver.findElement(By.cssSelector("[class*='login']"));
        System.out.println(loginContains.getText());

        WebElement registerStarts = driver.findElement(By.cssSelector("[class^='ico-register']"));
        System.out.println(registerStarts.getText());

        WebElement wishlistEnds = driver.findElement(By.cssSelector("[class$='wishlist']"));
        System.out.println(wishlistEnds.getText());

        WebElement cartContains = driver.findElement(By.cssSelector("[class*='cart']"));
        System.out.println(cartContains.getText());
    }
}





