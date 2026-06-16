package pages;

import base.BasePage;
import constants.ContextMenuConstants;
import constants.LoginPageConstant;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(id = LoginPageConstant.HOME_PAGE_TITLE)
    private WebElement myDemoApp;

    @FindBy(id = LoginPageConstant.ASCENDING_BTN)
    private WebElement ascBtn;

    @FindBy(id = LoginPageConstant.PRICE_ASCENDING_BTN)
    private WebElement priceAscBtn;



    public LoginPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void appOpened(){
        assertElementPresence(myDemoApp,"App logo and name");
    }

    public void clickAsc(){
        clickElement(ascBtn);
    }

    public void priceAsc(){
        clickElement(priceAscBtn);
    }

    public void priceAsc0(){
        By priceLocator = By.id("com.example.app:id/product_price");

        List<WebElement> priceElements = driver.findElements(priceLocator);


        List<WebElement> firstFourProducts = priceElements.subList(0, 4);

        List<Double> actualPrices = new ArrayList<>();

        for (WebElement element : firstFourProducts) {

            String rawPrice = element.getText().trim(); // Örn: "$15.99"// REGEX KULLANMADAN TEMİZLEME:// Başındaki $ işaretini kaldırır ve varsa virgülü noktaya çevirir

            String cleanedPrice = rawPrice.replace("$", "").replace(",", ".").trim();
// Eğer para birimi TL ise ve sondaysa şu da kullanılabilir:// String cleanedPrice = rawPrice.replace("TL", "").replace(",", ".").trim();double price = Double.parseDouble(cleanedPrice);

            actualPrices.add(price);

        }
    }






}
