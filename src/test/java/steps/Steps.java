package steps;

import dto.Input;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.DriverManager;
import po.Homepage;

import java.util.Map;


public class Steps
{
    DriverManager driverManager;
    Homepage homepage = new Homepage();

    @DataTableType
    public Input decode(Map<String, String> row)
    {
        return Input.decode(row);
    }

    @Given("i have opened a browser")
    public void iHaveOpenedABrowser()
    {
        driverManager = new DriverManager();
        homepage = new Homepage();
    }

    @When("i navigate to the homepage")
    public void iNavigateToTheHomepage()
    {
        homepage.go();
    }

    @And("input the following form data:")
    public void inputTheFollowingFormData(Input input)
    {
        homepage.populate(input);
    }

    @Then("I confirm the final page:")
    public void iConfirmTheFinalPage()
    {
        Assert.assertTrue(homepage.confirm());
    }
}










