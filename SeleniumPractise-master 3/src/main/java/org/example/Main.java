package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static java.lang.Thread.sleep;


public class Main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-opencart.ru/index.php");

        org.example.Tests tests = new org.example.Tests(driver);
        tests.MacbookTest();
        tests.IphoneTest();
        tests.AppleCinemaTest();
        tests.cart();
        tests.checkSum();

    }
}