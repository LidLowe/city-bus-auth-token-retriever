package kz.lidlowe.citybus.authtoken.retriever.simple.service;

/*
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.options.WaitUntilState;
import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class TokenService2 {

    private final AtomicReference<String> currentToken = new AtomicReference<>();
    private final BrowserManager browserManager;

    private BrowserContext browserContext;
    private Page page;

    public TokenService2(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @PostConstruct
    public void init() {
        System.out.println("[" + LocalDateTime.now() + "] Initializing Token Service... ");

        System.out.println("[" + LocalDateTime.now() + "] Creating new Browser Context... ");
        browserContext = browserManager.newContext();

        System.out.println("[" + LocalDateTime.now() + "] Creating new Page... ");
        page = browserContext.newPage();

        System.out.println("[" + LocalDateTime.now() + "] Navigating page to \"https://citybus.tha.kz/\"... ");
        page.navigate("https://citybus.tha.kz/",
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
        );
        page.reload(
                new Page.ReloadOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
        );
    }

    @Scheduled(fixedRate = 240_000)
    public void refreshToken() {
        System.out.println("[" + LocalDateTime.now() + "] Refreshing token... ");

        int maxRetries = 3;

        for (int i = 1; i <= maxRetries; i++) {
            try {
                System.out.println("[" + LocalDateTime.now() + "] Retry " + i + "...");
                System.out.println("[" + LocalDateTime.now() + "] Setting request waiter... ");
                Request targetRequest = page.waitForRequest(
                        "https://cdu-rest-api.tha.kz/route/list",
                        new Page.WaitForRequestOptions().setTimeout(30_000),
                        () -> {
                            System.out.println("[" + LocalDateTime.now() + "] Reloading page... ");
                            page.reload();
                        }
                );

                if (targetRequest != null) {
                    String token = targetRequest.headers().get("x-auth-token");
                    if (token != null && !token.isBlank()) {
                        System.out.println("[" + LocalDateTime.now() + "] Success: " + token);
                        currentToken.set(token);
                        break;
                    }
                }
            } catch (PlaywrightException e) {
                System.out.println("[" + LocalDateTime.now() + "] Time out");
            }
        }
    }

    public String getToken() {
        return currentToken.get();
    }

}

 */
