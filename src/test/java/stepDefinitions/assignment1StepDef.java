package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.JobPage;
import pages.LoginPage;
import utils.DriverFactory;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class assignment1StepDef {
    private static final Logger log = LoggerFactory.getLogger(assignment1StepDef.class);
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    JobPage jobPage = new JobPage(DriverFactory.getDriver());
    String randomMessage = "Test message - " + UUID.randomUUID().toString();
    List<List<String>> expectedNames =Arrays.asList(Arrays.asList("Izaiah Senger", "Ankit Kumar", "Ashish Kumar", "Summer Larkin", "Bill OKon"),Arrays.asList( "Ankit Kumar", "Ashish Kumar", "Rishikesh Choudhary"));
    List<String> jobTitles =   Arrays.asList("Software Developer", "Software Engineer");

  @Given("user is on login page")
    public void user_is_on_login_page() {
      loginPage.visitUrl("https://basecopy5.staging.pg-test.com/hub/newhub503949860203/auth/sign-in");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @And("user send message to recruiter")
    public void user_send_message_to_recruiter() {
        jobPage.clickOnDropDownElement();
        jobPage.goToInboxOfFirstJob();
        jobPage.typeMessageAndGoToInboxPage(randomMessage);
    }

    @Then("verify typed message")
    public void verify_typed_message() {
        String message = jobPage.getLastMessage();
        Boolean isHighlighted= jobPage.checkIfInboxIsHighlighted();
        Hooks.getSoftAssert().assertEquals(message, randomMessage, "message sent does not match");

        Hooks.getSoftAssert().assertTrue(isHighlighted);
    }

    @And("Go back using browser back button")
    public void go_back_using_browser_back_button() {
        jobPage.browserBackButton();
    }

    @Then("verify title of job number {string}")
    public void verify_job_title(String jobNumber) {
      int jobNum= Integer.parseInt(jobNumber);

        Hooks.getSoftAssert().assertEquals(jobPage.getJobTitle(jobNum), jobTitles.get(jobNum-1));
    }

    @Then("verify list of recruiters of job {string}")
    public void verify_recruiters_list(String jobNumber) {
       int jobNum = Integer.parseInt(jobNumber);

        List<String> recruitersName= jobPage.getRecruitersName(jobNum);
        for (int i = 0; i < recruitersName.size(); i++) {
            Hooks.getSoftAssert().assertEquals(recruitersName.get(i), expectedNames.get(jobNum-1).get(i), "Mismatch at index: " + i);
        }

    }

}
