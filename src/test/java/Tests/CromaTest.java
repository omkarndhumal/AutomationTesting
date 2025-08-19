package Tests;

import org.testng.annotations.Test;
import Base.BaseTest;
import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductPage;
public class CromaTest extends BaseTest {


    @Test
    public void laptopPurchaseTest() throws InterruptedException {
        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.searchFor("Laptops");
        home.clickOnLaptop();
        product.switchToChildWindow();
        product.addToCart();
        product.closePopup();
        cart.openCart();
        cart.removeFromCart();
    }
}
