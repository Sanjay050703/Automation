package corejava;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class checkboxses {

	public static void main(String[] args) {
		WebDriver driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		
		List<WebElement>
		
		chk = driver.findElements(By.xpath("//*[@type='checkbox']"));
		System.out.println(chk.size());
		  
		for(int i=0;i<chk.size();i++) {
			chk.get(i).click();
		}
		
	}

}
