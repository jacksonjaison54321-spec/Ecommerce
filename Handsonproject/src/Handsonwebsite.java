import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handsonwebsite {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://teststore.automationtesting.co.uk/index.php?controller=registration");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.id("field-id_gender-1")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='field-firstname']")).sendKeys("jack");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='field-lastname']")).sendKeys("alfred");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='field-email']")).sendKeys("181cs116@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='field-password']")).sendKeys("Jack97518*");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@data-action='show-password']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='optin']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='psgdpr']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='newsletter']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@data-link-action='save-customer']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[.='Sign out']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@id='_mobile_user_info'])//a[@rel='nofollow']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='field-email']")).click();
		Thread.sleep(2000);
		
			
		
		

	}

}
