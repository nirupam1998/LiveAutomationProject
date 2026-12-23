package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
import pages.root.RootPage;

public class HeaderOptions extends RootPage
{
	//WebDriver driver;
	public HeaderOptions(WebDriver driver) 
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']") private WebElement  myAccountDropDownMenu;
	@FindBy(xpath = "//a[normalize-space()='Register']") private WebElement registerOption;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']") private WebElement login;
	@FindBy(xpath="//i[@class='fa fa-phone']") private WebElement phoneIcon;
	@FindBy(xpath="//i[@class='fa fa-heart']") private WebElement heartIcon;
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']") private WebElement searchButton;
	@FindBy(xpath="//input[@placeholder='Search']") private WebElement searchBoxField;
	@FindBy(xpath="//a[@title='Shopping Cart']") private WebElement shoppingCart;
	@FindBy(xpath="//i[@class='fa fa-share']") private WebElement checkOutIcon;
	@FindBy(xpath="//span[normalize-space()='Checkout']") private WebElement checkOutLink;
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")
	private WebElement dropDownLogOutOption;
	
	public boolean isLogOutDropDownDisplay() {
		return elementsUtilities.elelemtIsDisplayed(dropDownLogOutOption);
	}
	public boolean isLoginDropDownDisplay() {
		return elementsUtilities.elelemtIsDisplayed(login);
	}
	public AccountLogOut cilckDropDownLogOutOption() {
		elementsUtilities.clickElement(dropDownLogOutOption);
		return new AccountLogOut(driver);
	}
	
	public ShoppingCartPage clickcheckOutIcon() {
		elementsUtilities.clickElement(shoppingCart);
		return new ShoppingCartPage(driver);
	}
	public ShoppingCartPage clickCheckOutLink() {
		elementsUtilities.clickElement(shoppingCart);
		return new ShoppingCartPage(driver);
	}
	public ShoppingCartPage clickShopingCart() {
		elementsUtilities.clickElement(shoppingCart);
		return new ShoppingCartPage(driver);
	}
	public SearchPage clickSearchButton()
	{
		elementsUtilities.clickElement(searchButton); //searchButton.click();
		return new SearchPage(driver);
	}
	public void setSearchBoxFieldValue(String product) {
		elementsUtilities.sendElementKeys(searchBoxField, product);
	}
	public ContactUs clickPhoneIcon()
	{
		elementsUtilities.clickElement(phoneIcon);//phoneIcon.click();
		return new ContactUs(driver);
	}
	
	public void clickMyAccountDropMenu()
	{
		elementsUtilities.clickElement(myAccountDropDownMenu);  //myAccountDropDownMenu.click();
	}
	public RegisterPage clickRegisterOption()
	{
		elementsUtilities.clickElement(registerOption);  //registerOption.click();
		//return new RegisterPage(driver);
		return new RegisterPage(getDriver());
	}
	
	public AccountLogin clickLogin()
	{
		elementsUtilities.clickElement(login); //login.click();
		//return new AccountLogin(driver);
		return new AccountLogin(getDriver());
	}
	public AccountLogin clickHeartIcon()
	{
		elementsUtilities.clickElement(heartIcon);  //heartIcon.click();
		return new AccountLogin(driver);
	}
}
