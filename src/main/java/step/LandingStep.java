package step;

import dto.MainDto;
import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.AllArgsConstructor;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ElementUtils;

@AllArgsConstructor
public class LandingStep {
    private MainDto mainDto;
    public void setupDriver(){
        WebDriverManager.chromedriver().setup();
        mainDto.setDriver(new ChromeDriver());
    }

    public void userOpenUrl(String url){
        mainDto.getDriver().get(url);
//        ElementUtils.waitForPageToBeReady(mainDto, 20);
        mainDto.getDriver().manage().window().maximize();
    }
}
