package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Base;

import java.util.ArrayList;
import java.util.List;

public class JobPage extends Base {
    public JobPage(WebDriver driver) {
        super(driver);
    }

    private By careerDropdown = By.id("navlist-ele-2");
    private By jobsOptions = By.xpath("//div[@class='Popover-module_transition__E2AoI Popover-module_entered__aOY1V']//button[@id='tab-option-0']");
    private By loginBtn = By.xpath("//button[@form='auth-standard-login-form']");
    private By firstJob = By.xpath("(//div[@class='ant-card-body'])[1]");
    private By messageCTA = By.xpath("(//div[@class='connection-recommendations']//div[@class='ctaContainer__totDE']//button[text()='Message'])[1]");
    private By editableDiv= By.xpath("//div[@contenteditable='true' and contains(@class,'fr-element')]");
    private By sendMessage =By.xpath("//div[@class='sendMessageBtn__NhCjS']");
    private By goToInbox = By.xpath("//button[text()='Go to Inbox']");
    private By inboxNavBar = By.xpath("//div[@id='navlist-ele-3']//button");
    private By lastMessage = By.xpath("(//div[@class='inbox__msg__bubble']//p)[last()]");

    public void clickOnDropDownElement(){
        hoverOnElement(careerDropdown);
        click(jobsOptions);
    }

    public void goToInboxOfFirstJob(){
        click(firstJob);
        click(messageCTA);
    }

    public void typeMessageAndGoToInboxPage(String message){
        type(editableDiv, message);
        click(sendMessage);
        click(goToInbox);
    }



    public String getLastMessage(){
       return getText(lastMessage);
    }


    public Boolean checkIfInboxIsHighlighted(){
        WebElement ele = find(inboxNavBar);
        String styleValue = ele.getAttribute("style");
        return styleValue.contains("color: rgb(144, 19, 254)") &&
                styleValue.contains("font-weight: 700") &&
                styleValue.contains("opacity: 1");

    }

    public String getJobTitle(int jobNumber){
         By jobTitle = By.xpath(String.format("(//div[@class='ant-card-body'])[%d]//div[@class='job-role']",jobNumber));

        return getText(jobTitle);
    }

    public List<String> getRecruitersName(int jobNum){
        List<String> recruiterNames = new ArrayList<>();

        By nextConnection = By.xpath(String.format("(//div[@class='ant-card-body'])[%d]//button[@aria-label='Next connection']", jobNum));
        By recruitersNameLocator = By.xpath(String.format("(//div[@class='ant-card-body'])[%d]//a//span", jobNum));
        List<WebElement> recruiters =  listOfWebElements(recruitersNameLocator);
        for (WebElement ele : recruiters) {
            findElement(ele);
            String name = ele.getText();
            recruiterNames.add(name);
            click(nextConnection);
        }
        return recruiterNames;
    }


}
