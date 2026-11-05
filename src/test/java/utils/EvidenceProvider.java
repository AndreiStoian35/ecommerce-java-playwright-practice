
package utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.BrowserContext;

public interface EvidenceProvider {
    Page getPage();
    BrowserContext getBrowserContext();
    boolean isTraceStarted();
    void setTraceStarted(boolean started);
}
