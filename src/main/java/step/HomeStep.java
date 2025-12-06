package step;

import dto.MainDto;
import lombok.AllArgsConstructor;
import org.testng.Assert;
import pages.AboutPage;
import pages.HomePage;
import pages.HowBlockEstateWorksPage;
import pages.PropertiesPage;
import utils.ElementUtils;

@AllArgsConstructor
public class HomeStep {
    private MainDto mainDto;
    private HomePage homePage;

    public void clickButton(String button) {
        mainDto.getDriver().findElement(homePage.getButton(button)).click();
    }

    public void validatePage(String page) {
        switch (page) {
            case "Properties" ->
                    Assert.assertTrue(ElementUtils.isElementVisible(mainDto.getDriver(), PropertiesPage.availablePropertiesHeader), "Available properties page not displayed");
            case "How it Works" ->
                    Assert.assertTrue(ElementUtils.isElementVisible(mainDto.getDriver(), HowBlockEstateWorksPage.howBlockEstateWorksHeader), "How Block Estate Works page not displayed");
            case "About" ->
                    Assert.assertTrue(ElementUtils.isElementVisible(mainDto.getDriver(), AboutPage.OurStoryHeader), "About page not displayed");
        }
    }
}
