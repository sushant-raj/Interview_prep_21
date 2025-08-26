package automation;

public class SearchTest{
	public static void main(String[] args){
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jcpenney.com/");
		WebElement search = driver.findElement(By.id("searchInputId").sendkeys("Shirt");
		driver.findElement(By.xpath("//button[@title='search']").click();
		driver.findElement(By.partialLinkText("St. John's Bay Womens Boat Neck Elbow Sleeve Blouse").click();
		driver.findElement(By.xpath("//button[@data-for='Going Bananas']").click();
		driver.findElement(By.xpath("//button[text()= 'large']").click();
		WebElement drop = driver.findElement(By.xpath("//select[@name='quantity']");
		Select select = new Select(drop);
		select.selectByValue(4);
		driver.findElement(By.xpath("//p[text()= 'Add to Cart']").click();	

	}
}