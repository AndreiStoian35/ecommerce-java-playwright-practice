
package utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Tracing;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FailureEvidenceExtension
        implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context)
            throws Exception {

        if (context.getExecutionException().isEmpty()) {
            return;
        }

        // Access the actual test instance
        EvidenceProvider test =
                (EvidenceProvider) context.getRequiredTestInstance();

        Page page = test.getPage();
        BrowserContext browserContext =
                test.getBrowserContext();

        if (page != null && !page.isClosed()) {
            byte[] screenshot = page.screenshot();

            Allure.addAttachment(
                    "Failure screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
            );
        }

        if (browserContext != null && test.isTraceStarted()) {
            Path trace = Paths.get(
                    "target", "traces",
                    context.getDisplayName() + ".zip"
            );

            Files.createDirectories(trace.getParent());

            browserContext.tracing().stop(
                    new Tracing.StopOptions().setPath(trace)
            );

            test.setTraceStarted(false);

            try (InputStream stream = Files.newInputStream(trace)) {
                Allure.addAttachment(
                        "Playwright trace",
                        "application/zip",
                        stream,
                        "zip"
                );
            }
        }
    }
}
