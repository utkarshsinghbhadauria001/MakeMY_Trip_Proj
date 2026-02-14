package stepdefinitions;
import base.Base;


import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.testng.Assert;
import utils.ExcelReader;
//import utils.ScreenshotUtil;
public class BookingSteps extends Base {
	@Given("user opens booking website")
	public void open() throws InterruptedException{
		launchBrowser();
		Thread.sleep(3000);
		closePopups();
		}
	@When("user checks cheapest day price")
	
	public void closePopups() {
		 
	    try {
	        driver.findElement(By.xpath("//img[@alt='minimize']")).click();
	        System.out.println("Robot popup closed");
	        Thread.sleep(2000);
	    } catch (Exception e) {
	        System.out.println("Robot popup not found");
	    }
	 
	    try {
	        driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
	        System.out.println("Login popup closed");
	        Thread.sleep(4000);
	    } catch (Exception e) {
	        System.out.println("Login popup not found");
	    }
//	    try {
//	    	driver.findElement(By.xpath("//img[@alt='minimize']")).click();
//	    }
	}
	
	@Then("cheapest day should be displayed")
//	public void display(){
//		ScreenshotUtil.takeScreenshot(driver,"Success");
//		//quitBrowser();
//		}
	public void check() throws InterruptedException{
		driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/div/div/div/div/div/div[2]/div[1]/div[1]/label/span")).click();
		 
		String from = ExcelReader.getCellData("Sheet1", 1, 0);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[2]/label/span")).click();
		String to = ExcelReader.getCellData("Sheet1", 1, 1);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Feb']")).click();
		Thread.sleep(10000);
     	String travelDate= ExcelReader.getCellData("Sheet1", 1, 2);
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[contains(@class,'primaryBtn font24 latoBold widgetSearchBtn')]")).click();
		System.out.println("From: "+from);
		System.out.println("TO: "+to);
		Assert.assertNotNull(to);
		Assert.assertNotNull(from);
		System.out.println("Date: "+ travelDate);
//		Assert.assertNotNull(travelDate);
		}
	}
