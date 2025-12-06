package pages;

import org.openqa.selenium.By;

public class HomePage {

    public By getButton(String buttonName){
        return By.xpath("//*[text()='"+buttonName+"']");
    }
}
