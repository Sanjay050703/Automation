package Selenium;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.findElement(By.id("vfb-7-1")).click();
		driver.findElement(By.id("vfb-7-2")).click();
		driver.findElement(By.id("vfb-7-3")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("vfb-7-2")).click();
		driver.findElement(By.id("vfb-7-1")).click();
		driver.findElement(By.id("vfb-6-0")).click();		
		Thread.sleep(3000);
		driver.findElement(By.id("vfb-7-2")).click();
		driver.findElement(By.id("vfb-6-2")).click();
		driver.findElement(By.id("vfb-6-1")).click();
	}

}
	