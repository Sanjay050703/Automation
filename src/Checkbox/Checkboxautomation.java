package Checkbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Checkboxautomation {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://demo.guru99.com/test/radio.html");
	driver.findElement(By.id("vfb-6-0")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("vfb-6-2")).click();
	

	}

}
