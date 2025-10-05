package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CareerPath;
import pages.LoginPage;
import utils.DriverFactory;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class assignment2StepDef {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    CareerPath careerPath = new CareerPath(DriverFactory.getDriver());
    List<String> jobTitles;

    @When("user navigates to career path")
    public void user_navigates_to_career_path() {
    careerPath.clickOnCareerPath();
    }

    @And("user visits different career path")
    public void user_visits_different_career_path() {
        jobTitles= careerPath.visitThreeCareerPath();
    }

    @Then("verify recently viewed list of careers")
    public void verify_recently_viewed_list_of_careers() {
        List<String> recentlyViewedList = (careerPath.getJobTitlesOnHomePageForRecentlyViewed());
        Collections.reverse(recentlyViewedList);
        for(int i=0;i<jobTitles.size();i++){
            Hooks.getSoftAssert().assertEquals(recentlyViewedList.get(i),jobTitles.get(i));
        }
    }

}
