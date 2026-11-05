package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.BrowserPicker;
import utils.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import com.microsoft.playwright.Tracing;
import utils.EvidenceProvider;
import utils.FailureEvidenceExtension;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;

@ExtendWith(FailureEvidenceExtension.class)
public class BaseTest implements EvidenceProvider {
    static ThreadLocal<Playwright>  playwright = new ThreadLocal<>();
    static ThreadLocal <Browser> browser = new ThreadLocal<>();
    protected boolean traceStarted = false;

    BrowserContext browserContext;
    Page page;

    @BeforeEach
    void setup(){
        Playwright pw  = Playwright.create();
        BrowserPicker browserType = new BrowserPicker(pw);
        pw.selectors().setTestIdAttribute("data-test");
        playwright.set(pw);

        browser.set(browserType.getBrowser(ConfigReader.getBrowser())
                .launch(new BrowserType.LaunchOptions().setHeadless(ConfigReader.getHeadlessMode()
                )));
        browserContext =  getBrowser().newContext();
        browserContext.tracing().start(
                new Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
        );
        traceStarted = true;

        page = browserContext.newPage();


    }

    @AfterEach
    void tearDown(){

            try {
                if(browserContext != null ) {
                    if(traceStarted){
                        browserContext.tracing().stop();
                        traceStarted = false;
                    }

                    browserContext.close();

                }
            }
            finally {

                try{

                    if(getBrowser()!= null){
                        getBrowser().close();

                    }

                } finally{
                    browser.remove();

                }
                try{
                    if(getPlaywright() != null){
                        getPlaywright().close();
                    }

                }
                finally{

                    playwright.remove();
                }
            }



    }

    @Override
    public Page getPage() {
        return page;
    }

    @Override
    public BrowserContext getBrowserContext() {
        return browserContext;
    }

    @Override
    public boolean isTraceStarted() {
        return traceStarted;
    }

    @Override
    public void setTraceStarted(boolean started) {
        traceStarted = started;
    }
    public static Browser getBrowser() {
        return browser.get();
    }

    public static Playwright getPlaywright() {
        return playwright.get();
    }
}
