package app.netlify.project.cart.shopping.react.page.data.loggers;

import app.netlify.project.cart.shopping.react.HomePage;
import app.netlify.project.cart.shopping.react.modals.ShoppingCartModal;

import com.microsoft.playwright.Page;

import org.slf4j.*;

public interface PageDataLoggers {

    public static final Logger logger = LoggerFactory.getLogger(PageDataLoggers.class);

    //home page product data logger method
    default void logHomePageProductData(Page page) {
        HomePage homePage = new HomePage(page);
        System.out.println("Home page displayed product data: " + "\n");

        //log home page product name(s)
        logger.info("Home page product name(s): " + homePage.getHomePageProductName());
        //log home page product unit price(s)
        logger.info("Home page product unit price(s): " + homePage.getHomePageProductUnitPrice());

        System.out.println("\n");
    }

    //shopping cart modal product data logger method
    default void logShopCartModalProductData(Page page) {
        ShoppingCartModal shoppingCartModal = new ShoppingCartModal(page);

        System.out.println("Shopping cart modal displayed product data: " + "\n");

        //log shopping cart modal title with product count
        logger.info("Shopping cart modal title with product count: " + shoppingCartModal.getShopCartModalTitle());
        //product table
        //log shopping cart modal product name(s)
        logger.info("Shopping cart modal product name(s): " + shoppingCartModal.getShopCartModalProductName());
        //log shopping cart modal product unit price(s)
        logger.info("Shopping cart modal product unit price(s): " + shoppingCartModal.getShopCartModalProductUnitPrice());
        //log shopping cart modal product quantity(ies)
        logger.info("Shopping cart modal product quantity(ies): " + shoppingCartModal.getShopCartModalProductQty());
        //log shopping cart modal total order price
        logger.info("Shopping cart modal total order price: " + shoppingCartModal.getShopCartModalTotalPrice());

        System.out.println("\n");
    }

}
