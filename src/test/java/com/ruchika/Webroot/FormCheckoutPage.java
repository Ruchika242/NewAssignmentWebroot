package com.ruchika.Webroot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FormCheckoutPage extends BaseClass {

	@Test

	public void validateBillingForm() {

		setup();

		acceptCookies();

		sleep();

		WebElement emailtextbox = driver.findElement(By.cssSelector("input[aria-label='Email Address']"));
		emailtextbox.sendKeys("chaudharyruchika3@gmail.com");

		WebElement firstName = driver.findElement(By.cssSelector("input[aria-label='First name']"));
		firstName.sendKeys("Ruchi");

		WebElement lastName = driver.findElement(By.cssSelector("input[aria-label='Last name']"));
		lastName.sendKeys("Chaudhary");

		WebElement address = driver.findElement(By.cssSelector("input[aria-label='Address']"));
		address.sendKeys("abc");

		sleep();

		WebElement country = driver.findElement(By.cssSelector("select[name='billing.country']"));
		selectFromDropDown(country, "Canada");

		WebElement region = driver.findElement(By.cssSelector("select[name='billing.state']"));
		selectFromDropDown(region, "Ontario");

		sleep();

		WebElement cityName = driver.findElement(By.cssSelector("input[name='billing.city']"));
		cityName.sendKeys("Brampton");

		sleep();

		WebElement postalCode = driver.findElement(By.cssSelector("input[name='billing.postal_code']"));
		postalCode.sendKeys("L7A5L3");


		sleep();

		teardown();

	}

}
