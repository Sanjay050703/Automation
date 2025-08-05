package Dropdown;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;


public class SelectProg {

	public static void main(String[] args) throws InterruptedException {
		WebDriver drive= new EdgeDriver();
		drive.get("https://demo.guru99.com/insurance/v1/register.php");
Select dd = new Select(drive.findElement(By.name("title")));
dd.selectByIndex(5);
dd.selectByValue("Duchess");

drive.findElement(By.name("title")).sendKeys("Doctor");
drive.findElement(By.name("firstname")).sendKeys("sanjay");
drive.findElement(By.name("lastname")).sendKeys("gade");
drive.findElement(By.name("phone")).sendKeys("6281264178");
drive.findElement(By.name("month")).sendKeys("july");
drive.findElement(By.name("date")).sendKeys("5");
drive.findElement(By.id("licencetype_f")).click();
Thread.sleep(3000);
drive .findElement(By.id("licencetype_t")).click();
Select dd1 = new Select(drive.findElement(By.name("year")));
dd1.selectByValue("1947");
Select dd2 = new Select(drive.findElement(By.name("month")));
dd2.selectByValue("7");
Select dd3 = new Select(drive.findElement(By.name("date")));
dd3.selectByValue("8");
Select dd4 =new Select(drive.findElement(By.name("licenceperiod")));
dd4.selectByValue("50");
Select dd5 = new Select(drive.findElement(By.name("occupation")));
dd5.selectByValue("5");  
drive.findElement(By.name("street")).sendKeys("Uppal,Hemanagar");
drive.findElement(By.name("city")).sendKeys("hyderabad");
drive.findElement(By.name("county")).sendKeys("india");
drive.findElement(By.name("post_code")).sendKeys("500078");
drive.findElement(By.name("email")).sendKeys("sanjay@123gmail.com");
drive.findElement(By.name("password")).sendKeys("sanjay123");
drive.findElement(By.name("c_password")).sendKeys("sanjay123");
drive.findElement(By.name("submit")).click();
drive.findElement(By.name("email")).sendKeys("sanjay@123gmail.com");
drive.findElement(By.name("password")).sendKeys("sanjay123");
drive.findElement(By.name("submit")).click();

	}

}
