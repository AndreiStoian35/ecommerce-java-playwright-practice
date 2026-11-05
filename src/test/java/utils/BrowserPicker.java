package utils;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class BrowserPicker {

    private final Playwright playwright;

    public BrowserPicker(Playwright playwright){
        this.playwright = playwright;
    }

    public BrowserType getBrowser(String browser){

        return switch (browser){
            case "firefox" -> playwright.firefox();
            case "safari"-> playwright.webkit();
            case "chrome","edge" ->playwright.chromium();
            default -> throw new RuntimeException("Browser not supported");
        };
    }


}
