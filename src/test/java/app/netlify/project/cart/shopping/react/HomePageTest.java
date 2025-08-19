package app.netlify.project.cart.shopping.react;

import app.netlify.project.cart.shopping.react.utilities.TestMethods;
import org.junit.jupiter.api.*;

public class HomePageTest extends TestMethods {

    //single product addition to shopping cart test

    // Test 001 -> add single product ("Sony Lens") to cart test
    @Test
    @DisplayName("Add Single Home Page Product To Cart Test")
    @Tag("Add_Single_Home_Page_Product_To_Cart")
    void addSingleHomepageProductToCartTest(){
        addSingleHomePageProductToCartTest();
    }

    //multiple products addition to shopping cart test

    // Test 001a -> add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to cart test
    @Test
    @DisplayName("Add Multiple Home Page Products To Cart Test")
    @Tag("Add_Multiple_Home_Page_Products_To_Cart")
    void addMultipleHomepageProductsToCartTest(){
        addMultipleHomePageProductsToCartTest();
    }

    //shopping cart modal product quantity update test

    // Test 002 -> update product ("Sony Lens") quantity test
    @Test
    @DisplayName("Update Shopping Cart Modal Product Quantity Test")
    @Tag("Update_Shopping_Cart_Modal_Product_Quantity")
    void updateProductQuantityCountTest(){
        //add single product ("Sony Lens") to cart test
        addSingleHomePageProductToCartTest();
        //update product ("Sony Lens") quantity test
        updateShopCartModalProductQtyTest();
    }

    //shopping cart modal product(s) removal tests

    // Test 003 -> remove single product ("Sony Lens") from cart test
    @Test
    @DisplayName("Remove Single Product From Cart Test")
    @Tag("Remove_Product_From_Cart")
    @Tag("Remove_Single_Product_From_Cart")
    void removeSingleProductFromCartTest(){
        //add single product ("Sony Lens") to cart test
        addSingleHomePageProductToCartTest();
        //remove single product ("Sony Lens") from cart test
        removeSingleProductFromShopCartModalTest();
    }

    // Test 003a -> remove multiple products ("Canon 1500D", "Canon EOS") from cart test
    @Test
    @DisplayName("Remove Multiple Products From Cart Test")
    @Tag("Remove_Product_From_Cart")
    @Tag("Remove_Multiple_Product_From_Cart")
    void removeMultipleProductFromCartTest(){
        //add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to cart test
        addMultipleHomePageProductsToCartTest();
        //remove multiple products ("Canon 1500D", "Canon EOS") from cart test
        removeMultipleProductsFromShopCartModalTest();
    }

    //add single/multiple product(s) to checkout tests

    // Test 004 -> add single product ("Sony Lens") to check out test (the addition to check out has failed, test has failed)
    @Test
    @DisplayName("Add Single Product To Checkout Test")
    @Tag("Add_Product_To_Checkout")
    @Tag("Add_Single_Product_To_Checkout")
    void addSingleProductToCheckoutTest(){
        //add single product ("Sony Lens") to cart test
        addSingleHomePageProductToCartTest();
        //add single product ("Sony Lens") to check out test
        addProductToCheckoutTest();
    }

    // Test 004a -> add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to check out test (the addition to check out has failed, test has failed)
    @Test
    @DisplayName("Add Multiple Products To Checkout Test")
    @Tag("Add_Product_To_Checkout")
    @Tag("Add_Multiple_Products_To_Checkout")
    void addMultipleProductToCheckoutTest(){
        //add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to cart test
        addMultipleHomePageProductsToCartTest();
        //add multiple products ("Sony Lens", "Canon 1500D", "Canon EOS", "Nikon Z 50") to check out test
        addProductToCheckoutTest();
    }

}
