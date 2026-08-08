package kz.lidlowe.citybus.authtoken.retriever.simple.service;
/*
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class TokenService {

    @Value("token-refresh")
    private final int TOKEN_REFRESH_RATE = 400_000;
    private final AtomicReference<String> currentToken = new AtomicReference<>();
    private final BrowserManager browserManager;

    public TokenService(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @PostConstruct
    public void init() {
        try {
            refreshToken();
        } catch (Exception e) {
            System.err.println("Не удалось получить токен при старте: " + e.getMessage());
        }
    }

    @Scheduled(fixedRate = TOKEN_REFRESH_RATE)
    public void refreshToken() {
        System.out.println("Trying to retrieve...");
        System.out.println(LocalDateTime.now());

        try (BrowserContext context = browserManager.newContext();
             Page page = context.newPage()) {

            System.out.println("Setting request waiter...");
            Request targetRequest = page.waitForRequest(
                    "**cdu-rest-api.tha.kz/configuration*",
                    new Page.WaitForRequestOptions().setTimeout(1_000_000),
                    () -> {
                        System.out.println("Navigating page...");
                        page.navigate("https://citybus.tha.kz/");
                        System.out.println("Reloading page...");
                        page.reload();
                    }
            );

            if (targetRequest != null) {
                String token = targetRequest.headers().get("x-auth-token");

                if (token != null && !token.isBlank()) {
                    System.out.println("Token successfully refreshed! " + token);
                    currentToken.set(token);
                }
            }

        } catch (Exception e) {
            System.err.println("Failed to refresh token: " + e.getMessage());
        }
    }

    public String getToken() {
        return currentToken.get();
    }

}
*/