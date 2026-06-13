package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

public class Tests {

     private WebDriver driver;
     private String price1 = "";
     private String price2 = "";
     private String price3 = "";
     private String price4 = "";

     File uploadFile = new File("C:\\Users\\FASGA_SUPER\\Pictures\\7013ad8e728e6552c06b782fc05d59bec54f7369.jpeg");

     public Tests(WebDriver driver) {
          this.driver = driver;
     }

     public void MacbookTest() {
          driver.findElement(By.partialLinkText("MacBook")).click();
          price1 = driver.findElement(By.cssSelector("#content > div > div.col-sm-4 > ul:nth-child(4) > li > h2")).getText();
          System.out.println("Указанная цена MacBook: " + price1);
          driver.findElement(By.id("button-cart")).click();
          driver.findElement(By.cssSelector("#product-product > ul > li:nth-child(1) > a > i")).click();
     }

     public void IphoneTest() {
          driver.findElement(By.partialLinkText("iPhone")).click();
          price2 = driver.findElement(By.cssSelector("#content > div:nth-child(1) > div.col-sm-4 > ul:nth-child(4) > li > h2")).getText();
          System.out.println("Указанная цена iPhone: " + price2);
          driver.findElement(By.id("button-cart")).click();
          driver.findElement(By.cssSelector("#product-product > ul > li:nth-child(1) > a > i")).click();
     }

     public void AppleCinemaTest() throws InterruptedException {
          driver.findElement(By.partialLinkText("Apple Cinema 30\"")).click(); // добавил экранирование кавычки
          driver.findElement(By.cssSelector("#input-option218 > div:nth-child(1) > label > input[type=radio]")).click();
          driver.findElement(By.cssSelector("#input-option223 > div:nth-child(1) > label > input[type=checkbox]")).click();
          driver.findElement(By.cssSelector("#input-option217")).click();
          driver.findElement(By.cssSelector("#input-option217 > option:nth-child(2)")).click();
          driver.findElement(By.cssSelector("#input-option209")).sendKeys("test");

          WebElement uploadButton = driver.findElement(By.cssSelector("#button-upload222"));
          uploadButton.click();
          Thread.sleep(2000);
          WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']"));
          fileInput.sendKeys(uploadFile.getAbsolutePath());
          Thread.sleep(1000);

          try {
               Thread.sleep(1000);
               driver.switchTo().alert().accept();
          } catch (Exception e) {

          }
          driver.findElement(By.cssSelector("#button-cart")).click();

          price3 = driver.findElement(By.cssSelector("#content > div:nth-child(1) > div.col-sm-4 > ul:nth-child(4) > li > h2")).getText();
          System.out.println("Указанная цена Apple Cinema: " + price3);
          driver.findElement(By.cssSelector("#product-product > ul > li:nth-child(1) > a > i")).click();
     }

     public void cart() {
          driver.findElement(By.cssSelector("#cart > button")).click();
          price4 = driver.findElement(By.cssSelector("#cart > ul > li:nth-child(2) > div > table > tbody > tr:nth-child(1) > td:nth-child(2)")).getText();
          System.out.println("Сумма всех продуктов в корзине: " + price4);
     }

     public static int parsePrice(String priceStr) {
          String digitsOnly = priceStr.replaceAll("[^\\d]", "");
          if (digitsOnly.isEmpty()) {
               return 0;
          }
          return Integer.parseInt(digitsOnly);
     }

     public void checkSum() {
          int Macbook = parsePrice(price1);
          int iPhone = parsePrice(price2);
          int AppleCinema = parsePrice(price3);
          int total = parsePrice(price4);
          int sum = Macbook + iPhone + AppleCinema;

          System.out.println("Сумма трёх товаров: " + sum + "р.");

          if (sum == total) {
               System.out.println("Цены на сайте указанны корректно");
          } else {
               System.out.println("Цены на сайте указанны с ошибкой");
          }
     }
}