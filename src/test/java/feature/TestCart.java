package feature;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import drivers.WebDriverFactory;
import page.CartPage;

import java.time.Duration;
import java.util.List;
import java.util.Set;


public class TestCart extends CartPage {

    // ─── URLs ────────────────────────────────────────────────────────────────
    private static final String CART_URL = "https://www.amazon.eg/-/en/gp/cart/view.html?ref_=nav_cart";
    private static final String PRODUCT_URL = "https://www.amazon.eg/-/en/Joyroom-ELECTRONIC_CABLE/dp/B0F99X2J19/ref=pd_sbs_d_sccl_2_5/261-8654297-0137027?pd_rd_w=RwE9N&content-id=amzn1.sym.9dae1e62-b512-48cd-85fa-47787caab40c&pf_rd_p=9dae1e62-b512-48cd-85fa-47787caab40c&pf_rd_r=J1TV3YPCQE5PHYCD2ZS4&pd_rd_wg=0UU9I&pd_rd_r=9f8710a0-7b70-41e3-826f-78d210a1e635&pd_rd_i=B0F99X2J19&psc=1";
    private static final String loginURL="https://www.amazon.eg/ap/signin?openid.pape.max_auth_age=900&openid.return_to=https%3A%2F%2Fwww.amazon.eg%2Fgp%2Fyourstore%2Fhome%3Flanguage%3Den%26path%3D%252Fgp%252Fyourstore%252Fhome%26useRedirectOnSuccess%3D1%26signIn%3D1%26action%3Dsign-out%26ref_%3Dnav_AccountFlyout_top_flyout_signout&language=en&openid.assoc_handle=egflex&openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0";



    private static final String USER_PHONE    = "+2001050379254";
    private static final String USER_PASSWORD = "Elemam1234";


    WebDriver driver;

    private WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.initDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        valid_login_page();
    }

    public void valid_login_page() {
        driver.get(loginURL);
        driver.findElement(emailInput).sendKeys(USER_PHONE);
        driver.findElement(loginButton).click();

        driver.findElement(passwordInput).sendKeys(USER_PASSWORD);
        driver.findElement(signIn).click();

        WebElement accountName =
                driver.findElement(By.id("nav-link-accountList-nav-line-1"));

        Assert.assertTrue(accountName.getText().contains("Hello"));
    }
//======== Valid T.C ======================================================
    @Test(priority = 1)
    public void verifyEmptyCart() {
        driver.get(CART_URL);
        String cartCount = driver.findElement(cartNumber).getText();
        Assert.assertEquals(cartCount, "0");

        String noItemsText = driver.findElement(cartMEmpty).getText();

        Assert.assertEquals(noItemsText, "No items"," Cart is not empty");
    }


    @Test(priority = 2)
    public void verifyAddItemToCart() {
        driver.get(PRODUCT_URL);

        driver.findElement(addToCartButton).click();

        String cartCount = driver.findElement(cartNumber).getText();
        Assert.assertEquals(cartCount, "1"," Item was not added to the cart");
    }

    @Test(priority = 3)
    public void verifyProductImageInCart() {
        driver.get(CART_URL);
        WebElement productImageInCart = driver.findElement(productImage);
        Assert.assertTrue(productImageInCart.isDisplayed(), "Product image is not displayed in the cart");
    }

    @Test(priority = 4)
    public void increaseNumberOfItemInCart() throws InterruptedException {
        driver.get(CART_URL);
        String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountBefore = Integer.parseInt(beforeText);
       wait.until(ExpectedConditions.visibilityOfElementLocated(increaseItem)).click();
       Thread.sleep(2000);
        String afterText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountAfter = Integer.parseInt(afterText);


        Assert.assertEquals(cartCountAfter, cartCountBefore + 1," Cart count did not increase after clicking the increase button");
    }

    @Test(priority = 5)
    public void decreaseNumberOfItemInCart() throws InterruptedException {
        driver.get(CART_URL);
        String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountBefore = Integer.parseInt(beforeText);
        wait.until(ExpectedConditions.visibilityOfElementLocated(decreaseItem)).click();

        Thread.sleep(1000);
        String afterText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountAfter = Integer.parseInt(afterText);


        Assert.assertEquals(cartCountAfter, cartCountBefore - 1," Cart count did not decrease after clicking the decrease button");
    }

    @Test(priority = 6)
    public void deleteItemUsingDeleteIcon() throws InterruptedException {
        driver.get(CART_URL);

        String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountBefore = Integer.parseInt(beforeText);
        driver.findElement(deleteItem).click();
        Thread.sleep(2000);
        String afterText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountAfter = Integer.parseInt(afterText);
        Assert.assertEquals(cartCountAfter, cartCountBefore - 1," Cart count did not decrease after clicking the delete icon");


    }


    @Test(dependsOnMethods = "verifyAddItemToCart",priority = 7)
    public void deleteItemUsingDeleteLink() throws InterruptedException {
        driver.get(CART_URL);

        String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountBefore = Integer.parseInt(beforeText);
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteItemLink)).click();

        Thread.sleep(1000);
        String afterText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartNumber)).getText();
        int cartCountAfter = Integer.parseInt(afterText);
        Assert.assertEquals(cartCountAfter, cartCountBefore - 1," Cart count did not decrease after clicking the delete link");


    }


    @Test(priority = 8)
    public void verifySelectMaxQuantity10() throws InterruptedException {
        driver.get(PRODUCT_URL);
       Thread.sleep(1000);
       driver.findElement(quantityBox).click();
        Actions actions = new Actions(driver);
        List<WebElement> options = driver.findElements(
                By.cssSelector("ul.a-nostyle.a-list-link li a")
        );

        int quantityBoxSize=options.size();

        for (int i = 0;i< quantityBoxSize; i++) {
            actions.sendKeys(Keys.ARROW_DOWN).perform();
        }
        actions.sendKeys(Keys.ENTER).perform();
        driver.findElement(addToCartButton).click();
        driver.get(CART_URL);
        int actualValue = Integer.parseInt(driver.findElement(NumberOfItemBox).getAttribute("value"));
        Assert.assertEquals(actualValue, quantityBoxSize, "Quantity is not set to"+quantityBoxSize);
    }

    @Test(priority = 13,dependsOnMethods = "verifySelectMaxQuantity10")
    public void verifyItemIsRemovedWhenQuantityIsCleared() throws InterruptedException {

        driver.get(CART_URL);

        for (int i = 0; i < 3; i++) {
            driver.findElement(NumberOfItemBox).sendKeys(Keys.ARROW_RIGHT);
            driver.findElement(NumberOfItemBox).sendKeys(Keys.BACK_SPACE);
        }
        driver.findElement(NumberOfItemBox).sendKeys(Keys.ENTER);

        Thread.sleep(1000);
        String cartText = driver.getPageSource();

        Assert.assertTrue(cartText.contains("No items")," Item was not removed from the cart when quantity was cleared");

    }

    @Test(priority = 4)
    public void verifyUserCanSelectAllItems() throws InterruptedException {
        driver.get(CART_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(selectAllItems)).click();
        Thread.sleep(1000);
        String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(Subtotal)).getText();

        Assert.assertTrue(subtotalText.contains("Subtotal"));

    }

     @Test(priority = 3)
    public void verifyUserCanDeselectAllItems()throws InterruptedException {
        driver.get(CART_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(deselectAllItems)).click();

         Thread.sleep(2000);
        String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(Subtotal)).getText();

        Assert.assertTrue(subtotalText.matches("No items selected")," All items were not deselected");

    }

    @Test(priority = 10)
    public void verifyUserCanSaveItemForLater() throws InterruptedException {
        driver.get(CART_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(saveForLater)).click();

        Thread.sleep(2000);
        String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(mSavedforlater)).getText();

        Assert.assertTrue(subtotalText.matches("Saved for later")," Item was not saved for later");

    }

    @Test(priority = 11)
   public void verifyUserCanMoveSavedItemBackToCart() throws InterruptedException {
        driver.get(CART_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(MoveToCart)).click();
        Thread.sleep(2000);

        String subtotalText =wait.until(ExpectedConditions.visibilityOfElementLocated(mSavedforlater)).getText();

        Assert.assertTrue(subtotalText.matches("No items saved for later")," Item was not moved back to cart");



    }


    @Test(priority = 12,dependsOnMethods = "verifyUserCanSaveItemForLater")
    public void verifyUserCanDeleteItemFromSavedForLater() throws InterruptedException {
        driver.get(CART_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteItemFromSavedForLater)).click();

        String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(mSavedforlater)).getText();

        Assert.assertTrue(subtotalText.matches("No items saved for later")," Item was not deleted from saved for later");
    }

    @Test(priority = 5)
    public void verifyCartTotal()  {
        driver.get(CART_URL);
        double itemPrice = Integer.parseInt(driver.findElement(this.itemPrice).getText());

        double quantity = Integer.parseInt(driver.findElement(NumberOfItemBox).getAttribute("value"));

        double actualSubtotal =  Double.parseDouble(
                driver.findElement(By.cssSelector("span.sc-price")).getText()
                        .replace("EGP", "")
                        .replace(",", "").trim());

        double expectedSubtotal = itemPrice * quantity;
        Assert.assertEquals(actualSubtotal,expectedSubtotal, "feature.Cart subtotal is incorrect");
    }



    @Test(dependsOnMethods = "verifyAddItemToCart",priority = 14)
    public void verifyClickProductImageOpensProductPage() {
        driver.get(CART_URL);
        String productUrl = wait.until(ExpectedConditions.visibilityOfElementLocated(productImage)).getAttribute("href");

        String parentTab = driver.getWindowHandle();

        driver.findElement(productImage).click();

        Set<String> tabs = driver.getWindowHandles();

        for (String tab : tabs) {
            if (!tab.equals(parentTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }

        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl, productUrl,
                "Clicking on product image did not open correct product page");
    }

    //========= Invaid TC ===========================================================
    @Test(priority = 9)
    public void verifyItemQuantityDoesNotExceedMaxValue() throws InterruptedException {
        driver.get(CART_URL);

        for (int i = 0; i < 3; i++) {
            driver.findElement(NumberOfItemBox).sendKeys(Keys.ARROW_RIGHT);
            driver.findElement(NumberOfItemBox).sendKeys(Keys.BACK_SPACE);
        }


        driver.findElement(NumberOfItemBox).sendKeys("1000");
        driver.findElement(updateButton).click();

        String actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(massageGreatThanMaxValue)).getText();

        Assert.assertTrue(actualMessage.contains("This seller has only")," Quantity exceeds the maximum value allowed");

    }

    @Test(priority = 9)
    public void verifyQuantityDoesNotAcceptLetters() {
        driver.get(CART_URL);

        for (int i = 0; i < 3; i++) {
            driver.findElement(NumberOfItemBox).sendKeys(Keys.ARROW_RIGHT);
            driver.findElement(NumberOfItemBox).sendKeys(Keys.BACK_SPACE);
        }
        driver.findElement(NumberOfItemBox).sendKeys("abc");
        String value = driver.findElement(NumberOfItemBox).getAttribute("value");

        Assert.assertTrue(value == null || value.isEmpty(), "Field should not accept letters");


    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        WebDriverFactory.quitDriver();
    }
}



