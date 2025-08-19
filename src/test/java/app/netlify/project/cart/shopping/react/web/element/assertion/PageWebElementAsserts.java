package app.netlify.project.cart.shopping.react.web.element.assertion;

import app.netlify.project.cart.shopping.react.HomePage;
import app.netlify.project.cart.shopping.react.modals.ShoppingCartModal;

import com.microsoft.playwright.Page;

import static org.junit.jupiter.api.Assertions.*;

public interface PageWebElementAsserts {

    //home page web element assert test method
    default void isHomePageWebElementVisible(Page page){
        HomePage homePage = new HomePage(page);
        //header
        //assert the home page title is visible
        assertTrue(homePage.isHomePageTitleVisible(), "The home page title isn't visible.");
        //assert the home page shopping cart icon button is visible
        assertTrue(homePage.isHomePageShopCartIconBtnVisible(), "The home page shopping cart icon button isn't visible.");
        //product table(list elements)
        //assert the home page product images are visible (as a list)
        assertTrue(homePage.isHomePageProductImgElementsVisible(), "The home page product images aren't visible.");
        //assert the home page product review stars are visible (as a list)
        assertTrue(homePage.isHomePageProductReviewStarElementsVisible(), "The home page product review stars aren't visible.");
        //assert the home page product names are visible (as a list)
        assertTrue(homePage.isHomePageProductNameElementsVisible(), "The home page product names aren't visible.");
        //assert the home page product unit prices are visible (as a list)
        assertTrue(homePage.isHomePageProductUnitPriceElementsVisible(), "The home page product unit prices aren't visible.");
        //assert the home page product "Add to cart" buttons are visible (as a list)
        assertTrue(homePage.isHomePageProductAddToCartBtnElementsVisible(), "The home page product 'Add to Cart' buttons aren't visible.");
        //footer
        //assert the home page footer GitHub creator link is visible
        assertTrue(homePage.isHomePageFooterGithubCreatorLinkVisible(), "The home page footer github creator link isn't visible.");
        //assert the home page footer built by subtext is visible
        assertTrue(homePage.isHomePageFooterBuiltBySubtextVisible(), "The home page footer built by subtext isn't visible.");
        //assert the home page footer creator link is visible
        assertTrue(homePage.isHomePageFooterCreatorLinkVisible(), "The home page footer creator link isn't visible.");
    }

    //shopping cart modal web element assert test method
    default void isShopCartModalPageWebElementVisible(Page page){
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //assert the shopping cart modal title is visible
        assertTrue(shoppingCartModal.isShopCartModalTitleVisible(), "The shopping cart modal title isn't visible.");
        //assert the shopping cart modal close button is visible
        assertTrue(shoppingCartModal.isShopCartModalCloseButtonVisible(), "The shopping cart modal close button isn't visible.");
        //product table
        //assert the shopping cart modal product images are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductImgVisible(), "The shopping cart modal product images aren't visible.");
        //assert the shopping cart modal product names are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductNameVisible(), "The shopping cart modal product names aren't visible.");
        //assert the shopping cart modal product unit prices are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductUnitPriceVisible(), "The shopping cart modal product unit prices aren't visible.");
        //assert the shopping cart modal product quantity decrease buttons are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductQtyDecreaseBtnVisible(), "The shopping cart modal product quantity decrease buttons aren't visible.");
        //assert the shopping cart modal product quantities are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductQtyVisible(), "The shopping cart modal product quantities decrease buttons aren't visible.");
        //assert the shopping cart modal product quantity increase buttons are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductQtyIncreaseBtnVisible(), "The shopping cart modal product quantity increase buttons aren't visible.");
        //assert the shopping cart modal product remove buttons are visible (as a list)
        assertTrue(shoppingCartModal.isShopCartModalProductRemoveBtnVisible(), "The shopping cart modal product remove buttons aren't visible.");
        //total
        //assert the shopping cart modal total price subtext is visible
        assertTrue(shoppingCartModal.isShopCartModalTotalSubtextVisible(), "The shopping cart modal total price subtext is visible.");
        //assert the shopping cart modal total price is visible
        assertTrue(shoppingCartModal.isShopCartModalTotalPriceVisible(), "The shopping cart modal total price is visible.");
        //assert the shopping cart modal checkout button is visible
        assertTrue(shoppingCartModal.isShopCartModalCheckoutButtonVisible(), "The shopping cart modal checkout button is visible.");
    }
}
