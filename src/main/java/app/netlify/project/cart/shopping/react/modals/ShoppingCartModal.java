package app.netlify.project.cart.shopping.react.modals;

import app.netlify.project.cart.shopping.react.utilities.BasePage;
import com.microsoft.playwright.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ShoppingCartModal extends BasePage {

    //shopping cart modal web elements
    private Locator shoppingCartModalTitle;
    private Locator shoppingCartModalCloseButton;
    //shopping cart table elements
    private Locator shoppingCartModalProductImgElements;
    private Locator shoppingCartModalProductNameElements;
    private Locator shoppingCartModalProductUnitPriceElements;
    private Locator shoppingCartModalProductQtyDecreaseBtnElements;
    private Locator shoppingCartModalProductQtyElements;
    private Locator shoppingCartModalProductQtyIncreaseBtnElements;
    private Locator shoppingCartModalProductRemoveBtnElements;
    //total
    private Locator shoppingCartModalTotalSubtext;
    private Locator shoppingCartModalTotalPrice;
    //button
    private Locator shoppingCartModalCheckoutButton;
    //empty shopping cart warning
    private Locator emptyShoppingCartWarning;

    public ShoppingCartModal(Page page) {
        super(page);

        //shopping cart element initializers
        shoppingCartModalTitle = page.locator("//div[@class='cart_head']/h2");
        shoppingCartModalCloseButton = page.locator("//div[@class='cart_head']/div");
        //shopping cart element initializers
        shoppingCartModalProductImgElements = page.locator("//div[@class='cart_items']//img");
        shoppingCartModalProductNameElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_info']/h4");
        shoppingCartModalProductUnitPriceElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_info']/h3");
        shoppingCartModalProductQtyDecreaseBtnElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_quantity']/span[1]");
        shoppingCartModalProductQtyElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_quantity']/b");
        shoppingCartModalProductQtyIncreaseBtnElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_quantity']/span[2]");
        shoppingCartModalProductRemoveBtnElements = page.locator("//div[@class='cart_items']//div[@class='cart_items_delete']");
        //total
        shoppingCartModalTotalSubtext = page.locator("//div[@class='cart_foot']/h3/small");
        shoppingCartModalTotalPrice = page.locator("//div[@class='cart_foot']/h3/b");
        //button
        shoppingCartModalCheckoutButton = page.locator("//div[@class='cart_foot']/button");
        //empty shopping cart warning
        emptyShoppingCartWarning = page.locator("//div[@class='cart_body']/h2");
    }

    //click set product increase quantity button method
    public void clickSetShopCartModalProductQtyIncreaseBtn(int index){
        int count = shoppingCartModalProductQtyIncreaseBtnElements.count();
        if (index >= 0 && index < count) {
            shoppingCartModalProductQtyIncreaseBtnElements.nth(index).click();
        }
    }

    //click set product decrease quantity button method
    public void clickSetShopCartModalProductQtyDecreaseBtn(int index){
        int count = shoppingCartModalProductQtyDecreaseBtnElements.count();
        if (index >= 0 && index < count) {
            shoppingCartModalProductQtyDecreaseBtnElements.nth(index).click();
        }
    }

    //click set product remove button method
    public void clickSetShopCartModalProductRemoveBtn(int index){
        int count = shoppingCartModalProductRemoveBtnElements.count();
        if (index >= 0 && index < count) {
            shoppingCartModalProductRemoveBtnElements.nth(index).click();
        }
    }

    //shopping cart product data getters
    public List<String> getShopCartModalProductName() {
        int count = shoppingCartModalProductNameElements.count();
        return IntStream.range(0, count)
                .mapToObj(i -> shoppingCartModalProductNameElements.nth(i).innerText())
                .collect(Collectors.toList());
    }
    public List<String> getShopCartModalProductUnitPrice() {
        int count = shoppingCartModalProductUnitPriceElements.count();
        return IntStream.range(0, count)
                .mapToObj(i -> shoppingCartModalProductUnitPriceElements.nth(i).innerText())
                .collect(Collectors.toList());
    }
    public List<String> getShopCartModalProductQty() {
        int count = shoppingCartModalProductQtyElements.count();
        return IntStream.range(0, count)
                .mapToObj(i -> shoppingCartModalProductQtyElements.nth(i).innerText())
                .collect(Collectors.toList());
    }
    //total
    public String getShopCartModalTotalPrice() {return shoppingCartModalTotalPrice.innerText();}

    //click "Checkout" button
    public void clickShopCartModalCheckoutBtn() {shoppingCartModalCheckoutButton.click();}

    //shopping cart text element getters
    public String getShopCartModalTitle() {return shoppingCartModalTitle.innerText();}
    //total
    public String getShopCartModalTotalSubtext() {return shoppingCartModalTotalSubtext.innerText();}

    //empty shopping cart warning getter
    public String getEmptyShopCartWarning() {return emptyShoppingCartWarning.innerText();}

    //shopping cart modal web element assert methods
    public boolean isShopCartModalTitleVisible() {return shoppingCartModalTitle.isVisible();}
    public boolean isShopCartModalCloseButtonVisible() {return shoppingCartModalCloseButton.isVisible();}
    //shopping cart modal table
    public boolean isShopCartModalProductImgVisible() {
        int count = shoppingCartModalProductImgElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductImgElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductNameVisible() {
        int count = shoppingCartModalProductNameElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductNameElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductUnitPriceVisible() {
        int count = shoppingCartModalProductUnitPriceElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductUnitPriceElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductQtyDecreaseBtnVisible() {
        int count = shoppingCartModalProductQtyDecreaseBtnElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductQtyDecreaseBtnElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductQtyVisible() {
        int count = shoppingCartModalProductQtyElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductQtyElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductQtyIncreaseBtnVisible() {
        int count = shoppingCartModalProductQtyIncreaseBtnElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductQtyIncreaseBtnElements.nth(i).isVisible());
    }
    public boolean isShopCartModalProductRemoveBtnVisible() {
        int count = shoppingCartModalProductRemoveBtnElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> shoppingCartModalProductRemoveBtnElements.nth(i).isVisible());
    }
    //total
    public boolean isShopCartModalTotalSubtextVisible() {return shoppingCartModalTotalSubtext.isVisible();}
    public boolean isShopCartModalTotalPriceVisible() {return shoppingCartModalTotalPrice.isVisible();}
    public boolean isShopCartModalCheckoutButtonVisible() {return shoppingCartModalCheckoutButton.isVisible();}

}