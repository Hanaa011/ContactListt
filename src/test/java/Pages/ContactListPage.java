package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilis.Driver;


import java.util.List;

public class ContactListPage {

    public ContactListPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }
    public boolean isContactPresent(String firstName, String lastName) {
        return dataCount.stream()
                .anyMatch(element -> element.getText().contains(firstName) && element.getText().contains(lastName));
    }

    @FindBy(id = "add-contact")
    public WebElement addContact;

    @FindBy(id = "logout")
    public WebElement logout;

    @FindBy(xpath = "//td[2]")
    public List<WebElement> dataCount;

    @FindBy(xpath = "//table//tr//td[4]")
    public List<WebElement> emailColumn;


}
