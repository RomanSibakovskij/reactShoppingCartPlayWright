package app.netlify.project.cart.shopping.react.utilities;

import app.netlify.project.cart.shopping.react.*;

import app.netlify.project.cart.shopping.react.modals.ShoppingCartModal;
import app.netlify.project.cart.shopping.react.web.element.assertion.PageWebElementAsserts;
import app.netlify.project.cart.shopping.react.page.text.element.assertion.PageTextElementAsserts;
import app.netlify.project.cart.shopping.react.page.data.loggers.PageDataLoggers;

import com.microsoft.playwright.Page;
import java.nio.file.Paths;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestMethods extends BaseTest implements PageWebElementAsserts, PageTextElementAsserts, PageDataLoggers {

    //add single product to shopping cart modal test

    //add single home page ("Sony Lens") product to cart test method
    protected void addSingleHomePageProductToCartTest(){
        BasePage basePage = new BasePage(page);
        HomePage homePage = new HomePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //log home page product data
        logHomePageProductData(page);
        //capture screenshot of the home page display
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Home Page Display.png")).setFullPage(true));
        //click set product ("Sony Lens") "Add to Cart" button
        homePage.clickSetProductAddToCartBtn(4);
        //click header shopping cart icon button
        homePage.clickHomePageShoppingCartIconBtn();
        //wait for elements to load
        basePage.waitForPageLoad(3000);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //log shopping cart modal product data
        logShopCartModalProductData(page);
        //assert the correct product has been added to the cart
        String expectedProductName = "Sony Lens";
        String actualProductName = shoppingCartModal.getShopCartModalProductName().getFirst();
        assertEquals(expectedProductName, actualProductName, "The added to cart product name doesn't match expectations, test has failed.");
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Add Single Product ('Sony Lens') To Cart Test Result.png")).setFullPage(true));
    }

    //add multiple products to shopping cart modal test

    //add multiple home page ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") products to cart test method
    protected void addMultipleHomePageProductsToCartTest(){
        BasePage basePage = new BasePage(page);
        HomePage homePage = new HomePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //log home page product data
        logHomePageProductData(page);
        //capture screenshot of the home page display
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Home Page Display.png")).setFullPage(true));
        //click set product ("Sony Lens") "Add to Cart" button
        homePage.clickSetProductAddToCartBtn(4);
        //click set product ("Canon 1500D") "Add to Cart" button
        homePage.clickSetProductAddToCartBtn(1);
        //click set product ("Canon EOS") "Add to Cart" button
        homePage.clickSetProductAddToCartBtn(7);
        //click set product ("Nikon Z 50") "Add to Cart" button
        homePage.clickSetProductAddToCartBtn(2);
        //click header shopping cart icon button
        homePage.clickHomePageShoppingCartIconBtn();
        //wait for elements to load
        basePage.waitForPageLoad(3000);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //log shopping cart modal product data
        logShopCartModalProductData(page);
        //assert the correct products have been added to the cart
        List<String> expectedProductNames = Arrays.asList("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50");
        List<String> actualProductNames = shoppingCartModal.getShopCartModalProductName();
        assertEquals(expectedProductNames, actualProductNames, "The added to cart product names list doesn't match expectations, test has failed.");
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Add Multiple Products ('Sony Lens', 'Canon 1500D', 'Canon EOS', 'Nikon Z 50') To Cart Test Result.png")).setFullPage(true));
    }

    //update product quantity in shopping cart modal test

    //update shopping cart modal product quantity test method
    protected void updateShopCartModalProductQtyTest(){
        BasePage basePage = new BasePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //capture screenshot of the shopping cart modal display before quantity change
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display Before Product Quantity Change.png")).setFullPage(true));
        //click product quantity increase button
        shoppingCartModal.clickSetShopCartModalProductQtyIncreaseBtn(0);
        //capture screenshot of the shopping cart modal display after first product quantity change (increment)
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After First Product Quantity Increment.png")).setFullPage(true));
        //click product quantity increase button
        shoppingCartModal.clickSetShopCartModalProductQtyIncreaseBtn(0);
        //capture screenshot of the shopping cart modal display after second product quantity change (increment)
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After Second Product Quantity Increment.png")).setFullPage(true));
        //click product quantity increase button
        shoppingCartModal.clickSetShopCartModalProductQtyIncreaseBtn(0);
        //capture screenshot of the shopping cart modal display after third product quantity change (increment)
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After Third Product Quantity Increment.png")).setFullPage(true));
        //click product quantity increase button
        shoppingCartModal.clickSetShopCartModalProductQtyIncreaseBtn(0);
        //capture screenshot of the shopping cart modal display after fourth product quantity change (increment)
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After Fourth Product Quantity Increment.png")).setFullPage(true));
        //click product quantity decrease button
        shoppingCartModal.clickSetShopCartModalProductQtyDecreaseBtn(0);
        //capture screenshot of the shopping cart modal display after first product quantity change (decrement)
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After First Product Quantity Decrement.png")).setFullPage(true));
        //click product quantity decrease button
        shoppingCartModal.clickSetShopCartModalProductQtyDecreaseBtn(0);
        //assert the expected quantity is displayed
        String expectedQuantity = "3";
        String actualQuantity = shoppingCartModal.getShopCartModalProductQty().getFirst();
        assertEquals(expectedQuantity, actualQuantity, "The displayed shopping cart modal product quantities don't match, test has failed.");
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Update Shopping Cart Modal Product ('Sony Lens') Quantity Test Result.png")).setFullPage(true));
    }

    //single/multiple product(s)removal from shopping cart modal tests

    //remove single product from shopping cart modal test method
    protected void removeSingleProductFromShopCartModalTest(){
        BasePage basePage = new BasePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //capture screenshot of the shopping cart modal display before single product removal
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display Before Single Product Removal.png")).setFullPage(true));
        //click set product remove button
        shoppingCartModal.clickSetShopCartModalProductRemoveBtn(0);
        //wait for elements to load
        basePage.waitForPageLoad(1500);
        //assert the expected empty shopping cart warning is displayed
        assertEquals("Cart is empty", shoppingCartModal.getEmptyShopCartWarning(), "The displayed empty shopping cart warning message doesn't match or the warning isn't visible.");
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Remove Single Product ('Sony Lens') From Shopping Cart Modal Test Result.png")).setFullPage(true));
    }

    //remove multiple products ("Canon 1500D", "Canon EOS") from shopping cart modal test method
    protected void removeMultipleProductsFromShopCartModalTest(){
        BasePage basePage = new BasePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //capture screenshot of the shopping cart modal display before single product removal
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display Before Single Product Removal.png")).setFullPage(true));
        //click set product ("Canon 1500D") remove button
        shoppingCartModal.clickSetShopCartModalProductRemoveBtn(1);
        //capture screenshot of the shopping cart modal display after first single product removal
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After First Single Product ('Canon 1500D') Removal.png")).setFullPage(true));
        //assert the correct products remain the cart
        List<String> expectedProductNamesAfterFirstRemoval = Arrays.asList("Sony Lens", "Canon EOS", "Nikon Z 50");
        List<String> actualProductNamesAfterFirstRemoval = shoppingCartModal.getShopCartModalProductName();
        assertEquals(expectedProductNamesAfterFirstRemoval, actualProductNamesAfterFirstRemoval, "The shopping cart modal product names list don't match expectations after first removal, test has failed.");
        //click set product ("Canon EOS") remove button
        shoppingCartModal.clickSetShopCartModalProductRemoveBtn(1);
        //capture screenshot of the shopping cart modal display after second single product removal
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display After Second Single Product ('Canon EOS') Removal.png")).setFullPage(true));
        //assert the correct products remain the cart
        List<String> expectedProductNamesAfterSecondRemoval = Arrays.asList("Sony Lens", "Nikon Z 50");
        List<String> actualProductNamesAfterSecondRemoval = shoppingCartModal.getShopCartModalProductName();
        assertEquals(expectedProductNamesAfterSecondRemoval, actualProductNamesAfterSecondRemoval, "The shopping cart modal product names list don't match expectations after second removal, test has failed.");
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Remove Multiple Products ('Canon 1500D', 'Canon EOS') From Shopping Cart Modal Test Result.png")).setFullPage(true));
    }

    //add product(s) to check out tests
    protected void addProductToCheckoutTest(){
        BasePage basePage = new BasePage(page);
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);
        //wait for elements to load
        basePage.waitForPageLoad(3500);
        //home page web element assert
        isHomePageWebElementVisible(page);
        //home page text element assert
        isHomePageTextElementAsExpected(page);
        //shopping cart modal web element assert
        isShopCartModalPageWebElementVisible(page);
        //shopping cart modal text element assert
        isShopCartModalTextElementAsExpected(page);
        //capture screenshot of the shopping cart modal display
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Shopping Cart Modal Display.png")).setFullPage(true));
        //click "Checkout" button
        shoppingCartModal.clickShopCartModalCheckoutBtn();
        //throw an error if the checkout button isn't operational
        String expectedURL = "https://react-shopping-cart-project.netlify.app/checkout";
        String actualURL = page.url();
            if (!actualURL.equals(expectedURL)) {
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Add Single(Multiple) Product(s) To Checkout Test Result(failure).png")).setFullPage(true));
            throw new AssertionError("Navigation to checkout page failed. Expected URL: '" + expectedURL + "', but actual URL was: '" + actualURL + "'");
        }
        //capture screenshot of the test result
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/Add Single(Multiple) Product(s) To Checkout Test Result.png")).setFullPage(true));
    }

}