package Praticsesanajy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class mousedoubleclick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		Actions act= new Actions(driver);
		WebElement sanjay=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(sanjay).perform();
		Thread.sleep(4000);
		driver.switchTo().alert().accept();

	}

}
