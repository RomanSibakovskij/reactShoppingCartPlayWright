package app.netlify.project.cart.shopping.react.page.text.element.assertion;

import app.netlify.project.cart.shopping.react.HomePage;
import app.netlify.project.cart.shopping.react.modals.ShoppingCartModal;

import com.microsoft.playwright.Page;

import static org.junit.jupiter.api.Assertions.*;

public interface PageTextElementAsserts {


    //home page text element asserts
    default void isHomePageTextElementAsExpected(Page page) {
        HomePage homePage = new HomePage(page);
        //header
        //assert the home page title matches expectations
        assertEquals("React Shopping Cart", homePage.getHomePageTitle(), "The home page title doesn't match expectations.");
        //footer
        //assert the home page footer GitHub creator link text matches expectations
        assertEquals("github.com/gulshancodes/react-shopping-cart", homePage.getHomePageFooterGithubCreatorLink(), "The home page footer GitHub creator link text doesn't match expectations.");
        //assert the home page footer built by subtext matches expectations
        assertEquals("BUILT BY |  GULSHAN SONGARA", homePage.getHomePageFooterBuiltBySubtext(), "The home page footer built by subtext doesn't match expectations.");
    }

    //shopping cart modal text element assert test method
    default void isShopCartModalTextElementAsExpected(Page page) {
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //assert the shopping cart modal total price subtext matches expectations
        assertEquals("Total:", shoppingCartModal.getShopCartModalTotalSubtext(), "The shopping cart modal total price subtext doesn't match expectations.");
    }

}
