package Praticsesanajy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class licious {
	WebDriver driver;
	
	@Test(priority=1)
	
	void open() {
		driver=new EdgeDriver();
		driver.get("https://www.licious.in/");
		driver.manage().window().maximize();
	}

}
