package app.netlify.project.cart.shopping.react;

import app.netlify.project.cart.shopping.react.utilities.BasePage;
import com.microsoft.playwright.*;

import java.util.*;
import java.util.stream.*;

public class HomePage extends BasePage {

    //home page web elements
    //header
    private Locator homePageTitle;
    private Locator homePageShoppingCartIconBtn;
    //product table
    private Locator homePageProductImgElements;
    private Locator homePageProductReviewStarElements;
    private Locator homePageProductNameElements;
    private Locator homePageProductUnitPriceElements;
    private Locator homePageProductAddToCartBtnElements;
    //footer
    private Locator homePageFooterGithubCreatorLink;
    private Locator homePageFooterBuiltBySubtext;
    private Locator homePageFooterCreatorLink;

    public HomePage(Page page) {
        super(page);

        homePageTitle = page.locator("//div[@class='navbar']/h4");
        homePageShoppingCartIconBtn = page.locator("//div[@class='nav_menu']/div[@class='cart_icon']");
        //list elements
        homePageProductImgElements = page.locator("//div[@class='home_content']//img");
        homePageProductReviewStarElements = page.locator("//div[@class='home_content']//strong");
        homePageProductNameElements = page.locator("//div[@class='home_content']//h4");
        homePageProductUnitPriceElements = page.locator("//div[@class='home_content']//h3");
        homePageProductAddToCartBtnElements = page.locator("//div[@class='home_content']//button");
        //footer
        homePageFooterGithubCreatorLink = page.locator("//footer//a[@class='repo_link']");
        homePageFooterBuiltBySubtext = page.locator("//footer//p");
        homePageFooterCreatorLink = page.locator("//footer//p/a");
    }

    //click header shopping cart button
    public void clickHomePageShoppingCartIconBtn() {homePageShoppingCartIconBtn.click();}

    //click set product "Add to cart" button method
    public void clickSetProductAddToCartBtn(int index){
        int count = homePageProductAddToCartBtnElements.count();
        if (index >= 0 && index < count) {
            homePageProductAddToCartBtnElements.nth(index).click();
        }
    }

    //home page product data getters
    public List<String> getHomePageProductName() {
        int count = homePageProductNameElements.count();
        return IntStream.range(0, count)
                .mapToObj(i -> homePageProductNameElements.nth(i).innerText())
                .collect(Collectors.toList());
    }
    public List<String> getHomePageProductUnitPrice() {
        int count = homePageProductUnitPriceElements.count();
        return IntStream.range(0, count)
                .mapToObj(i -> homePageProductUnitPriceElements.nth(i).innerText())
                .collect(Collectors.toList());
    }

    //home page text element getters
    //header
    public String getHomePageTitle() {return homePageTitle.innerText();}
    //footer
    public String getHomePageFooterGithubCreatorLink() {return homePageFooterGithubCreatorLink.innerText();}
    public String getHomePageFooterBuiltBySubtext() {return homePageFooterBuiltBySubtext.innerText();}

    //home page web element assert methods
    //header
    public boolean isHomePageTitleVisible() {return homePageTitle.isVisible();}
    public boolean isHomePageShopCartIconBtnVisible() {return homePageShoppingCartIconBtn.isVisible();}
    //product table (list elements)
    public boolean isHomePageProductImgElementsVisible() {
        int count = homePageProductImgElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> homePageProductImgElements.nth(i).isVisible());
    }
    public boolean isHomePageProductNameElementsVisible() {
        int count = homePageProductNameElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> homePageProductNameElements.nth(i).isVisible());
    }
    public boolean isHomePageProductReviewStarElementsVisible() {
        int count = homePageProductReviewStarElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> homePageProductReviewStarElements.nth(i).isVisible());
    }
    public boolean isHomePageProductUnitPriceElementsVisible() {
        int count = homePageProductUnitPriceElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> homePageProductUnitPriceElements.nth(i).isVisible());
    }
    public boolean isHomePageProductAddToCartBtnElementsVisible() {
        int count = homePageProductAddToCartBtnElements.count();
        return java.util.stream.IntStream.range(0, count)
                .allMatch(i -> homePageProductAddToCartBtnElements.nth(i).isVisible());
    }
    //footer
    public boolean isHomePageFooterGithubCreatorLinkVisible() {return homePageFooterGithubCreatorLink.isVisible();}
    public boolean isHomePageFooterBuiltBySubtextVisible() {return homePageFooterBuiltBySubtext.isVisible();}
    public boolean isHomePageFooterCreatorLinkVisible() {return homePageFooterCreatorLink.isVisible();}

}