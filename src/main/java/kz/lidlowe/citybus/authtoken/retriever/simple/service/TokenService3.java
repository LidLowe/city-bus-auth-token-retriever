package kz.lidlowe.citybus.authtoken.retriever.simple.service;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class TokenService3 {

    private final AtomicReference<String> currentToken = new AtomicReference<>();
    private final BrowserManager browserManager;
    private Page currentPage;

    public TokenService3(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @PostConstruct
    public void init() {
        System.out.println("[" + OffsetDateTime.now() + "] Initializing Token Service");

        System.out.println("[" + OffsetDateTime.now() + "] Creating new browser context");
        BrowserContext browserContext = browserManager.newContext();
        System.out.println("[" + OffsetDateTime.now() + "] Creating new page");
        currentPage = browserContext.newPage();

        System.out.println("[" + OffsetDateTime.now() + "] Navigating page to \"https://citybus.tha.kz/\"");
        currentPage.navigate(
                "https://citybus.tha.kz/",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.LOAD)
        );

        System.out.println("[" + OffsetDateTime.now() + "] Setting environment");
        int maxRetries = 10;
        for(int i = 1; i <= maxRetries; i++) {
            try {
                Request request = currentPage.waitForRequest(
                        "**www.google.com/recaptcha/api2/reload**",
                        new Page.WaitForRequestOptions().setTimeout(60_000),
                        () -> {
                            System.out.println("[" + OffsetDateTime.now() + "] Reloading...");
                            currentPage.reload();
                        }
                );

                if (request.response().ok()) {
                    System.out.println("[" + OffsetDateTime.now() + "] Initialization done");
                    refreshToken();
                    break;
                }
            } catch (PlaywrightException e) {
                System.out.println("[" + OffsetDateTime.now() + "] Time out");
            }
        }
    }

    @Scheduled(fixedRate = 100_000, initialDelay = 100_000)
    public void refreshToken() {
        System.out.println("[" + OffsetDateTime.now() + "] Refreshing token");

        int maxRetries = 3;
        for (int i = 1; i <= maxRetries; i++) {
            try {
                System.out.println("[" + OffsetDateTime.now() + "] Retry " + i + "...");
                System.out.println("[" + OffsetDateTime.now() + "] Setting request waiter... ");
                Request targetRequest = currentPage.waitForRequest(
                        "**cdu-rest-api.tha.kz/configuration**",
                        new Page.WaitForRequestOptions().setTimeout(30_000),
                        () -> {
                            System.out.println("[" + OffsetDateTime.now() + "] Reloading page... ");
                            currentPage.reload();
                        }
                );

                if (targetRequest != null) {
                    String token = targetRequest.headers().get("x-auth-token");
                    if (token != null && !token.isBlank()) {
                        System.out.println("[" + OffsetDateTime.now() + "] Success: " + token);
                        currentToken.set(token);
                        break;
                    }
                }
            } catch (PlaywrightException e) {
                System.out.println("[" + OffsetDateTime.now() + "] Time out");
            }
        }
    }

    public String getToken() {
        return currentToken.get();
    }

}
