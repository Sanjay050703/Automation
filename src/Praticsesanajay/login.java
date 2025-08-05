package Praticsesanajay;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class login {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("uid")).sendKeys("mngr627346");
		driver.findElement(By.name("password")).sendKeys("vytetys");
		Thread.sleep(5000);
		driver.findElement(By.name("btnReset")).click();

	}

}
