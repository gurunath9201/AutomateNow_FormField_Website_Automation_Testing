package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.FormFieldPage;
import utils.BaseTest;

public class FormFieldsTest extends BaseTest{
	private FormFieldPage formPage;
	
	@BeforeMethod
	public void initPage()
	{
		formPage=new FormFieldPage(driver);
	}
	
	@Test
	public void TC01_verifyPageTitle()
	{
		Assert.assertTrue(formPage.getPageTitle().contains("Form Fields"));
		System.out.println("TC01 Passed - Page Title Correct");
	}
	
	@Test
	public void TC02_enterName()
	{
		formPage.enterName("Rahul Patil");
		Assert.assertEquals(formPage.getNameValue(), "Rahul Patil");
		System.out.println("TC02 Passed - Name Field Correct");
	}
	
	@Test
	public void TC03_enterPassword()
	{
		formPage.enterPassword("Test@1234");
		Assert.assertEquals(formPage.getPasswordValue(), "Test@1234");
		System.out.println("TC03 Passed - Password Field Correct");
	}
	
	@Test
	public void TC04_selectSingleCheckbox()
	{
		formPage.selectDrink("water");
		Assert.assertTrue(formPage.isDrinkChecked("water"));
		System.out.println("TC04 Passed - Water Checkbox Selected");
	}
	
	@Test
	public void TC05_selectMultipleCheckboxes()
	{
		formPage.selectDrink("water","coffee","wine");
		Assert.assertTrue(formPage.isDrinkChecked("water"));
		Assert.assertTrue(formPage.isDrinkChecked("coffee"));
		Assert.assertTrue(formPage.isDrinkChecked("wine"));
		Assert.assertFalse(formPage.isDrinkChecked("milk"));
		System.out.println("TC05 Passed - Multiple Checkboxes Selected");
	}
	
	@Test
	public void TC06_selectAllCheckboxes()
	{
		formPage.selectDrink("water","milk","coffee","wine","ctrl-alt-delight");
		Assert.assertTrue(formPage.isDrinkChecked("water"));
		Assert.assertTrue(formPage.isDrinkChecked("milk"));
		Assert.assertTrue(formPage.isDrinkChecked("coffee"));
		Assert.assertTrue(formPage.isDrinkChecked("wine"));
		Assert.assertTrue(formPage.isDrinkChecked("ctrl-alt-delight"));
		System.out.println("TC06 Passed - All Checkboxes Selected");
	}
	
	@Test
	public void TC07_selectRedRadio()
	{
		formPage.selectColor("red");
		Assert.assertTrue(formPage.isColorSelected("red"));
		System.out.println("TC07 Passed - Red Radio Selected");
	}
	
	@Test
	public void TC08_radioMutuallyExclusive()
	{
		formPage.selectColor("red");
		formPage.selectColor("blue");
		Assert.assertTrue(formPage.isColorSelected("blue"));
		Assert.assertFalse(formPage.isColorSelected("red"));
		System.out.println("TC08 Passed - Radio Buttons Mutually Exclusive");
	}
	
	@Test
	public void TC09_verifyAllRadioButtons()
	{
		for(String color:new String[] {"red","blue","yellow","green","pink"})
		{
			formPage.selectColor(color);
			Assert.assertTrue(formPage.isColorSelected(color));
		}
		System.out.println("TC09 Passed - All Radio Buttons OK");
	}
	
	@Test
	public void TC10_dropdownYes()
	{
		formPage.selectAutomationOption("Yes");
		Assert.assertEquals(formPage.getSelectedAutomationOption(), "Yes");
		System.out.println("TC10 Passed - Dropdown Yes Selected");
	}
	
	@Test
	public void TC11_dropdownNo()
	{
		formPage.selectAutomationOption("No");
		Assert.assertEquals(formPage.getSelectedAutomationOption(), "No");
		System.out.println("TC11 Passed - Dropdown No Selected");
	}
	
	@Test
	public void TC12_dropdownUndecided()
	{
		formPage.selectAutomationOption("Undecided");
		Assert.assertEquals(formPage.getSelectedAutomationOption(), "Undecided");
		System.out.println("TC12 Passed - Dropdown Undecided Selected");
	}
	
	@Test
	public void TC13_enterEmail()
	{
		formPage.enterEmail("rahul@test.com");
		Assert.assertEquals(formPage.getEmailValue(), "rahul@test.com");
		System.out.println("TC13 Passed - Email Correct");
	}
	
	@Test
	public void TC14_enterMessage()
	{
		formPage.enterMessage("Hello Selenium World!");
		Assert.assertEquals(formPage.getMessageValue(), "Hello Selenium World!");
		System.out.println("TC14 Passed - Message Correct");
	}
	
	@Test
	public void TC15_submitButtonVisible()
	{
		Assert.assertTrue(formPage.isSubmitButtonDisplayed());
		System.err.println("TC15 Passed - Submit Button Visible");
	}
	
	@Test
	public void TC16_completeFormE2E()
	{
		formPage.enterName("Priya Sharma");
		formPage.enterPassword("MyPass@999");
		formPage.selectDrink("water","coffee");
		formPage.selectColor("blue");
		formPage.selectAutomationOption("Yes");
		formPage.enterEmail("priya@test.com");
		formPage.enterMessage("Complete E2E Automation Test!");
		
		Assert.assertEquals(formPage.getNameValue(), "Priya Sharma");
		Assert.assertTrue(formPage.isDrinkChecked("water"));
		Assert.assertTrue(formPage.isDrinkChecked("coffee"));
		Assert.assertTrue(formPage.isColorSelected("blue"));
		Assert.assertEquals(formPage.getSelectedAutomationOption(), "Yes");
		formPage.clickSubmit();
		System.out.println("TC16 Passed - Complete E2E Form Submitted!");
	}
	
	@Test
	public void TC17_emptyFormValidation()
	{
		formPage.clickSubmit();
		Assert.assertTrue(driver.getCurrentUrl().contains("practice-automation.com"));
		System.out.println("TC17 Passed - Empty Form Validation Working");
	}
	
	@Test
	public void TC18_verifyPageURL()
	{
		Assert.assertTrue(driver.getCurrentUrl().contains("form-fields"));
		System.out.println("TC18 Passed - URL Correct");
	}
}