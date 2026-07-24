package PracticeDemo.PracticeDemo;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Ex1 {

	public static void main(String[] args) {
		
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		String tittle = driver.getTitle();
		System.out.println(tittle);
		driver.close();
	}
}