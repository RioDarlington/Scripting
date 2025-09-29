package po;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.DriverManager;

import java.util.List;

import static utils.Element.scrollIntoView;
import static utils.StringUtils.getCurrentDirectory;


public class Homepage extends DriverManager
{
    private final String URL = "https://scriptng.com/practise-site/selenium-form-automation-practice/";
    private final By FIRSTNAME = By.id("form-field-field_be967aa");
    private final By LASTNAME = By.id("form-field-last_name");
    private final By EMAIL = By.id("form-field-email");
    private final By GENDER = By.cssSelector("[type='radio']");
    private final By DOB = By.id("form-field-dob");
    private final By BUTTON = By.xpath("//button[text()='Next']");
    private final By MOBILE = By.id("form-field-mobile");
    private final By HOBBIES = By.cssSelector("[type='checkbox']");
    private final By SUBJECT = By.id("form-field-subject");
    private final By PICTURE = By.id("form-field-Picture");
    private final By ADDRESS = By.id("form-field-address1");
    private final By CITY = By.id("form-field-city");
    private final By STATE = By.id("form-field-field_a1f76da");
    private final By ZIP = By.id("form-field-zip");
    private final By CONFIRMATION = By.tagName("h2");
    private final String CONFIRMATION_MESSAGE = "Student registration form";
    private final By COMMENT = By.id("form-field-comments");

    public void go()
    {
        webDriver.get(URL);
    }

    public void populate(dto.Input input)
    {
        webDriver.findElement(FIRSTNAME).sendKeys(input.getFirstName());
        webDriver.findElement(LASTNAME).sendKeys(input.getLastName());
        webDriver.findElement(EMAIL).sendKeys(input.getEmail());

        List<WebElement> webElementsGender = webDriver.findElements(GENDER);
        switch (input.getGender().toLowerCase())
        {
            case "male":
            {
                webElementsGender.get(0).click();
                break;
            }
            case "female":
            {
                webElementsGender.get(1).click();
                break;
            }
            case "other":
            {
                webElementsGender.get(2).click();
                break;
            }
        }

        webDriver.findElement(DOB).sendKeys(input.getDOB());
        WebElement button = webDriver.findElement(BUTTON);
        scrollIntoView(button);
        button.click();
        webDriver.findElement(MOBILE).sendKeys(input.getMobile());

        List<WebElement> webElementsHobbies = webDriver.findElements(HOBBIES);
        switch (input.getHobbies().toLowerCase())
        {
            case "sports":
            {
                webElementsHobbies.get(0).click();
                break;
            }
            case "reading":
            {
                webElementsHobbies.get(1).click();
                break;
            }
            case "music":
            {
                webElementsHobbies.get(2).click();
                break;
            }
        }

        WebElement subjectDropDown = webDriver.findElement(SUBJECT);
        subjectDropDown.click();
        List<WebElement> subjectDropDownOptions = subjectDropDown.findElements(By.tagName("option"));
        for (WebElement option : subjectDropDownOptions)
        {
            if (option.getText().equalsIgnoreCase(input.getSubject()))
            {
                option.click();
                break;
            }
        }

        String imageLocator = getCurrentDirectory()+"\\img\\"+input.getPicture();
        WebElement picUpload = webDriver.findElement(PICTURE);
        picUpload.sendKeys(imageLocator);

        webDriver.findElement(ADDRESS).sendKeys(input.getAddress());
        webDriver.findElement(CITY).sendKeys(input.getCity());
        webDriver.findElement(STATE).sendKeys(input.getState());
        webDriver.findElement(ZIP).sendKeys(input.getZip());

        List<WebElement> webElementsNextButtons = webDriver.findElements(BUTTON);
        scrollIntoView(webElementsNextButtons.get(1));
        webElementsNextButtons.get(1).click();


        webDriver.findElement(COMMENT).sendKeys(input.getComment());

    }
    public boolean confirm()
    {
        return webDriver.findElement(CONFIRMATION).getText().equals(CONFIRMATION_MESSAGE);
    }
}
