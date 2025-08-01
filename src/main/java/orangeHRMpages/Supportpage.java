package orangeHRMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Supportpage {
	private	WebDriver driver;

public	Supportpage(WebDriver driver){
		this.driver=driver;
	}


private By drop = By.xpath("//p[@class='oxd-userdropdown-name']");
private By sl= By.linkText("Support");


public void dropsu() {
	driver.findElement(drop).click();
}

public void sppt() {
	driver.findElement(sl).click();
}
}
