package stepDefination;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Stepdefinations {
	WebDriver Driver;
	 String Expected = "";
	 String Actual = "";
	@Given("I launch the URL {String} in a browser")
	public void LaunchBrowser(String Url) {
		Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.get(Url);    
	}

	@When("I enter username as {username}")
	public void EnterUsername(String username) {
		Driver.findElement(By.name("username")).sendKeys(username);
	    
	}

	@When("I enter password as {pass}")
	public void EnterPassword(String pass) {
		Driver.findElement(By.name("password")).sendKeys(pass);
	   
	}

	@When("I click the login button")
	public void ClickLoginButton() {
		Driver.findElement(By.name("btnsubmit")).click();;
	}

	@Then("I should see the dashboard page")
	public void VerifyDashBoard() {
		if(Driver.findElement(By.xpath("//li[@id='mi_dashboard_php']//a[@href='dashboard.php'][normalize-space()='Dashboard']")).isDisplayed())
		{
			Reporter.log("Displayed in Home page",true);
		}
	   
	}

	@When("I close the browser")
	public void CloseBrowser() {
		Driver.quit();
	    
	}

	@When("I navigate to the Add Supplier page")
	public void NavigateAddSupplierpage() {
		Driver.findElement(By.xpath("//li[@id='mi_a_suppliers']//a[@href='a_supplierslist.php'][normalize-space()='Suppliers']")).click();
	   Driver.findElement(By.xpath("")).click();
	}

	@When("I capture the supplier number")
	public void CaptureSupplierNumber() {
	   Driver.findElement(By.name("x_Supplier_Number")).click();
	}

	@When("I enter supplier name as {sname}")
	public void EnterSUpplierName(String sname) {
		Driver.findElement(By.name("x_Supplier_Name")).sendKeys(sname);
	   
	}

	@When("I enter address as {Adress}")
	public void EnterAddress(String Address) {
		Driver.findElement(By.name("x_Address")).sendKeys(Address);
	   
	}

	@When("I enter city as {city}")
	public void EnterCity(String City) {
		Driver.findElement(By.name("x_City")).sendKeys(City);
	    
	}

	@When("I enter country as {Country}")
	public void EnterCountry(String Country) {
		Driver.findElement(By.name("x_Country")).sendKeys(Country);
	  
	}

	@When("I enter contact person as {cperson}")
	public void EnterContactPerson(String cperson) {
		Driver.findElement(By.name("x_Contact_Person")).sendKeys(cperson);
	   
	}

	@When("I enter phone number as {pname}")
	public void EnterPhoneName(String pname) {
		Driver.findElement(By.name("x_Phone_Number")).sendKeys(pname);
	  
	}

	@When("I enter email as {Email}")
	public void EnterEmail(String Email) {
		Driver.findElement(By.name("x__Email")).sendKeys(Email);
	   
	}

	@When("I click the Add button")
	public void ClickAddButton() {
		Driver.findElement(By.name("//button[@id='btnAction']")).click();
		
	   
	}

	@Then("I verify the supplier is created")
	public void VerifysupplierCreated() {
		Actual = Driver.findElement(By.xpath("")).getText();
		Reporter.log(Expected+"------------"+Actual,true);
		Assert.assertEquals(Actual, Expected,"customer number not found in tables");
	   
	}




}
