package com.MavenIntegration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class maven_integration {
	WebDriver driver;
	String ChromeBaseUrL = "https://practicetestautomation.com/practice-test-login/";
	String FireFoxBaseUrl = "https://www.hbo.com/";
	String EdgeBaseUrl = "https://www.primevideo.com/offers/nonprimehomepage/ref=dv_web_force_root";
	

	@Test(priority = 0)
	public void ChromeTest() {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium_Complete_Programmes\\Multiple_Browser_TestNG\\chromebrowser\\chromedriver.exe");
		 driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get(ChromeBaseUrL);
	     driver.quit();
		}
	
	@Test (priority=1)
	public void FirefoxTest() {
		System.setProperty("webdriver.gecko.driver", "C:\\Selenium_Complete_Programmes\\Multiple_Browser_TestNG\\firefoxbrowser\\geckodriver.exe");
		 driver = new FirefoxDriver();
		 driver.manage().window().maximize();
	     driver.get(FireFoxBaseUrl);
	     driver.quit();
	}
	
	@Test (priority =2)
	public void EdgeTest() {
		System.setProperty("webdriver.edge.driver", "C:\\Selenium_Complete_Programmes\\Multiple_Browser_TestNG\\edgebrowser\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
	     driver.get(EdgeBaseUrl);
	     driver.quit();
	}
	
	@Test (priority = 3)
	public void ChromeTest1() {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium_Complete_Programmes\\Multiple_Browser_TestNG\\chromebrowser\\chromedriver.exe");
		 driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get(ChromeBaseUrL);
		
	     String expectedTitle = "Downloads | Selenium";
	     String actualTitle = driver.getTitle();
	     String url = driver.getCurrentUrl();
	     int urlLength = url.length();
	     System.out.println("Current URL: " + url);
	     System.out.println("URL Length: " + urlLength);
	     
	     if(actualTitle.equals(expectedTitle))
	     {
	    	 System.out.println("Title matched: Test Script passed: Did a wonderful job");
	    	 
	     }
	     else{
	     
	    	 System.out.println("Title not matched: Test Script Failed: Mentor is Bad");
	     }
	     driver.navigate().refresh();
	     
	     if(actualTitle.equals(expectedTitle))
	     {
	    	 System.out.println("Title matched: Test Script passed: Did a wonderful job");
	    	 
	     }
	     else{
	     
	    	 System.out.println("Title not matched: Test Script Failed: Mentor is Bad");
	     }
	     driver.quit();
	}
	
	
	@Test(priority = 4)
	public  void idlocator()
	{
	System.setProperty("webdriver.chrome.driver","C:\\Selenium_Complete_Programmes\\locators_in_selenium\\chromebrowser\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.manage().window().maximize();
	driver.findElement(By.id("username")).sendKeys("student");
	driver.findElement(By.name("password")).sendKeys("Password123");
	//driver.findElement(By.xpath("/html/body/div/div/section/section/div[1]/button"));
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	
	driver.quit();
	}
	
	@Test(priority = 5)
	public  void idlocator1()
	{
	System.setProperty("webdriver.chrome.driver","C:\\Selenium_Complete_Programmes\\locators_in_selenium\\chromebrowser\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.manage().window().maximize();
	driver.findElement(By.id("username")).sendKeys("student");
	driver.findElement(By.name("password")).sendKeys("Password123");
	//driver.findElement(By.xpath("/html/body/div/div/section/section/div[1]/button"));
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	
	driver.quit();
	}

	

}
