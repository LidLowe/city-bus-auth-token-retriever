package kz.lidlowe.citybus.authtoken.retriever.simple.service;

import com.microsoft.playwright.*;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

@Component
public class BrowserManager {

    private Playwright playwright;
    private Browser browser;

    public BrowserManager() {}

    @PostConstruct
    public void init() {
        System.out.println("Starting browser manager...");

        playwright = Playwright.create(
                new Playwright.CreateOptions()
                        .setEnv(Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1"))
        );
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setArgs(List.of(
                                "--disable-blink-features=AutomationControlled",
                                "--no-sandbox",
                                "--disable-web-security"  // убирает CSP ограничения
                        ))
                        .setExecutablePath(Paths.get("C:/Users/LidLowe/AppData/Local/ms-playwright/chromium-1228/chrome-win64/chrome.exe"))
        );

        System.out.println("Browser manager started");
    }

    @PreDestroy
    public void stop() {
        browser.close();
        playwright.close();

        System.out.println("Browser manager stopped");
    }

    public BrowserContext newContext() {
        return browser.newContext();
    }
}
