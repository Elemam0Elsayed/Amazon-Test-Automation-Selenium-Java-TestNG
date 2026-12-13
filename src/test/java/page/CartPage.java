package page;

import org.openqa.selenium.By;

public class CartPage {
    // ─── Locators ────────────────────────────────────────────────────────────

    public static By emailInput = By.id("ap_email_login");
    public static By passwordInput = By.id("ap_password");
    public static By loginButton = By.cssSelector("span > input");
    public static By signIn = By.id("signInSubmit");
    public static By cartNumber = By.xpath("//*[@id=\"nav-cart-count\"]");
    public static By cartMEmpty = By.xpath("//*[@id='sc-buy-it-again']/div[1]");
    public static By addToCartButton = By.xpath("//input[@id=\"add-to-cart-button\"]");
    public static By deleteItem = By.xpath("//*[@data-a-selector=\"decrement-icon\"]");
    public static By increaseItem = By.xpath("//span[@data-a-selector='increment-icon']");
    public static By decreaseItem = By.xpath("//*[@data-a-selector=\"decrement\"]");
    public static By NumberOfItemBox = By.xpath("//*[@name=\"quantityBox\"]");
    public static By updateButton = By.xpath("//*[@data-action=\"update\"]");
    public static By massageGreatThanMaxValue = By.xpath("//*[@data-feature-id=\"quantity-popover-content\"]");
    public static By deleteItemLink = By.cssSelector("input[data-feature-id='item-delete-button']");
    public static By selectAllItems = By.xpath("//*[@id=\"select-all\"]");
    public static By Subtotal = By.xpath("//*[@id=\"sc-subtotal-label-activecart\"]");
    public static By deselectAllItems = By.xpath("//*[@id=\"deselect-all\"]");
    public static By saveForLater = By.xpath("//input[@data-feature-id='save-for-later-action']");
    public static By mSavedforlater = By.xpath("//*[@id=\"sc-saved-cart-list-caption-text\"]");
    public static By MoveToCart = By.xpath("//input[@data-action='move-to-cart']");
    public static By mMoveToCart = By.id("sc-saved-cart-list-caption-text");
    public static By deleteItemFromSavedForLater = By.xpath("//*[@name=\"submit.delete-saved.823a17ad-9ae3-42b3-a414-c9aaa09ba1d4\"]");
    public static By itemPrice = By.cssSelector(".sc-apex-cart-price .a-price-whole");
    public static By productImage = By.xpath("//*[@class=\"a-spacing-mini sc-item-content-group sc-image-wrapper\"]//a");
    public static By quantityBox = By.xpath("//*[@class=\"a-dropdown-prompt\"]");
    public static By NumberOfItemBoxInProductPage = By.xpath("//*[@class=\"a-dropdown-prompt\"]");

}
