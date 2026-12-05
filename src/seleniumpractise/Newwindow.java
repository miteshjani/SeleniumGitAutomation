package seleniumpractise;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Newwindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:/Projects/chromedriver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
//		Switching window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://rahulshettyacademy.com/course-library");
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String partWindowId = it.next();
		String childWindow = it.next();
		driver.switchTo().window(childWindow);	
		String courseName = driver.findElements(By.cssSelector("h3.font-bold.text-lg.leading-snug.mb-1")).get(1)
				.getText();
		driver.switchTo().window(partWindowId);
		WebElement name =driver.findElement(By.cssSelector("[name='name']"));
		name.sendKeys(courseName);
//		Screenshot
		File filename =name.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(filename, new File("logo.png"));
//		driver.quit();
//		Get height and width
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
	}

}
