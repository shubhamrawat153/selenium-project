package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Base;

import java.util.ArrayList;
import java.util.List;

public class CareerPath extends Base {

    public CareerPath(WebDriver driver) {
        super(driver); // pass driver to BasePage
    }

    private By careerDropdown = By.id("navlist-ele-2");
    private By careerPathOptions = By.xpath("//div[@class='Popover-module_transition__E2AoI Popover-module_entered__aOY1V']//button[@id='tab-option-2']");
    private By careerPathBreadcrumb = By.xpath("//span[text()='Career Paths']");
    private By recentlyViewedCareers = By.xpath("//div[@class='career-path-block career-container-row']//a");
    private By div = By.id("headlessui-portal-root");
    private By homeNav = By.id("navlist-ele-0");

    public void clickOnCareerPath() {
        hoverOnElement(careerDropdown);
        click(careerPathOptions);
    }


    public List<String> visitThreeCareerPath() {
        find(div);
        List<String> jobTitles = new ArrayList<>();
        actions.moveByOffset(0, 0).click().build().perform();
        try {
            Thread.sleep(1000);                        //there is flakiness here sometimes pop up appears twice even after closing it
        }
        catch (InterruptedException e) {
        }
        actions.moveByOffset(0, 0).click().build().perform();
        for (int i = 1; i <= 3; i++) {
            By viewCareerPathCTA = By.xpath(String.format("(//div[@id='other-career-path']//div[@class='careerCardV2Wrapper__cg_VH']//button[text()='View career path'])[%d]",i));
            By viewCareerPathTitel = By.xpath(String.format("(//div[@id='other-career-path']//div[@class='careerCardV2Wrapper__cg_VH']//a)[%d]",i));
            jobTitles.add(getText(viewCareerPathTitel));
            click(viewCareerPathCTA);
            click(careerPathBreadcrumb);
            actions.moveByOffset(0, 0).click().build().perform();
        }
        return jobTitles;
    }

    public List<String> getJobTitlesOnHomePageForRecentlyViewed(){
        click(homeNav);
        List<String> jobTitles = new ArrayList<>();
        List<WebElement> recentlyViewedCareersList = listOfWebElements(recentlyViewedCareers);
        if (recentlyViewedCareersList.size() > 3) {
            recentlyViewedCareersList = recentlyViewedCareersList.subList(0, 3);
        }

        for(WebElement ele: recentlyViewedCareersList){
            findElement(ele);
            jobTitles.add(ele.getText());
        }
           return jobTitles;
    }
}




