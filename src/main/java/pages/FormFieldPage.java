package pages;

import java.time.Duration;
import java.util.Iterator;

import org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi.ecDSAShake128;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.internal.invokers.AbstractParallelWorker.Arguments;

import io.github.bonigarcia.wdm.managers.VoidDriverManager;
import io.opentelemetry.sdk.metrics.internal.view.SumAggregation;

public class FormFieldPage {
	private WebDriver driver;
	private WebDriverWait wait;
	
	//Locators
	private By nameField=By.id("name-input");
	private By passwordField=By.cssSelector("input[type='password']");
	private By checkboxWater=By.id("drink1");
	private By checkboxMilk=By.id("drink2");
	private By checkboxCoffee=By.id("drink3");
	private By checkboxWine=By.id("drink4");
	private By checkboxCtrlAlt=By.id("drink5");
	private By radioRed=By.id("color1");
	private By radioBlue=By.id("color2");
	private By radioYellow=By.id("color3");
	private By radioGreen=By.id("color4");
	private By radioPink=By.id("color5");
	private By automationDropDown=By.id("automation");
	private By emailField=By.id("email");
	private By messageTextarea=By.id("message");
	private By submitButton=By.id("submit-btn");
	
	public FormFieldPage(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	public void enterName(String name)
	{
		WebElement e1=wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
		e1.clear();
		e1.sendKeys(name);
	}
	
	public void enterPassword(String password)
	{
		WebElement e2=driver.findElement(passwordField);
		e2.clear();
		e2.sendKeys(password);
	}
	
	public void selectDrink(String... drinks)
	{
		for(String drink:drinks)
		{
			By locator;
			switch(drink.toLowerCase())
			{
				case "water": locator=checkboxWater;
							break;
				case "milk": locator=checkboxMilk;
							break;
				case "coffee": locator=checkboxCoffee;
							break;
				case "wine": locator=checkboxWine;
							break;
				case "ctrl-alt-delight": locator=checkboxCtrlAlt;
							break;
				default:
						continue;
			}
			WebElement cb=driver.findElement(locator);
			if(!cb.isSelected())
			{
				((org.openqa.selenium.JavascriptExecutor)driver).executeScript("arguments[0].click()", cb);
			}
		}
	}
	
	public void selectColor(String color)
	{
		By locator;
		switch(color.toLowerCase())
		{
			case "red": locator=radioRed;
						break;
			case "blue": locator=radioBlue;
						break;
			case "yellow": locator=radioYellow;
						break;
			case "green": locator=radioGreen;
						break;
			case "pink": locator=radioPink;
						break;
			default: return;
		}
		WebElement element=driver.findElement(locator);
		((org.openqa.selenium.JavascriptExecutor)driver).executeScript("arguments[0].click()", element);
	}
	
	public void selectAutomationOption(String option)
	{
		Select select=new Select(driver.findElement(automationDropDown));
		select.selectByVisibleText(option);
	}
	
	public void enterEmail(String email)
	{
		WebElement e3=driver.findElement(emailField);
		e3.clear();
		e3.sendKeys(email);
	}
	
	public void enterMessage(String message)
	{
		WebElement e4=driver.findElement(messageTextarea);
		e4.clear();
		e4.sendKeys(message);
	}
	
	public void clickSubmit()
	{
		WebElement btn=driver.findElement(submitButton);
		((org.openqa.selenium.JavascriptExecutor)driver).executeScript("arguments[0].click()", btn);
	}
	
	public String getNameValue() {
		return driver.findElement(nameField).getAttribute("value");
	}
	
	public String getPasswordValue()
	{
		return driver.findElement(passwordField).getAttribute("value");
	}
	
	public String getEmailValue()
	{
		return driver.findElement(emailField).getAttribute("value");
	}
	
	public String getMessageValue()
	{
		return driver.findElement(messageTextarea).getAttribute("value");
	}
	
	public String getPageTitle()
	{
		return driver.getTitle();
	}
	
	public boolean isDrinkChecked(String drink)
	{
		By locator;
		switch(drink.toLowerCase())
		{
			case "water": locator=checkboxWater;
							break;
			case "milk": locator=checkboxMilk;
							break;
			case "coffee": locator=checkboxCoffee;
							break;
			case "wine": locator=checkboxWine;
							break;
			case "ctrl-alt-delight": locator=checkboxCtrlAlt;
							break;
			default: return false;
		}
		return driver.findElement(locator).isSelected();
	}
	
	public boolean isColorSelected(String color)
	{
		By locator;
		switch(color.toLowerCase())
		{
			case "red": locator=radioRed;
						break;
			case "blue": locator=radioBlue;
						break;
			case "yellow": locator=radioYellow;
						break;
			case "green": locator=radioGreen;
						break;
			case "pink": locator=radioPink;
						break;
			default: return false;
		}
		return driver.findElement(locator).isSelected();
	}
	
	public String getSelectedAutomationOption()
	{
		return new Select(driver.findElement(automationDropDown)).getFirstSelectedOption().getText();
	}
	
	public boolean isSubmitButtonDisplayed()
	{
		return driver.findElement(submitButton).isDisplayed();
	}
}



















