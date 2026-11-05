package pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    BasePage(Page page){
        this.page = page;
    }
}
