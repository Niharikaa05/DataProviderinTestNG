package com.dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {
    WebDriver driver;

    @Test(dataProvider = "EasyCalculation")
    public void Browser(String UserName, String PassWord) throws Exception {
        driver = new ChromeDriver();
        driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
        driver.manage().window().maximize();

        driver.findElement(By.id("log_email")).sendKeys(UserName);
        driver.findElement(By.id("log_password")).sendKeys(PassWord);
        driver.findElement(By.xpath("//input[@name='log_submit']")).click();

        Thread.sleep(5000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @DataProvider(name = "EasyCalculation")
    public Object[][] passData() {
        Object[][] data = new Object[3][2];

        data[0][0] = "9740673180";
        data[0][1] = "raghubn";

        data[1][0] = "9740673180";
        data[1][1] = "raghubn@123";

        data[2][0] = "7121928898";
        data[2][1] = "raghubn2@123" ;
        // (last value not fully visible in image)

        return data;
    }
}