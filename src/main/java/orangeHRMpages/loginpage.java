package orangeHRMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
 private	WebDriver driver;
	// 1
public	loginpage(WebDriver driver){
		this.driver=driver;
	}
private	By us= By.name("username");
private	By pwd= By.name("password");
private	By btn= By.cssSelector("button[type='submit']");
	
	public void username(String user) {
		driver.findElement(us).sendKeys(user);
	}
	
	public void password(String pass) {
		driver.findElement(pwd).sendKeys(pass);
	}
	
	public void button(){
		driver.findElement(btn).click();
	}
}
