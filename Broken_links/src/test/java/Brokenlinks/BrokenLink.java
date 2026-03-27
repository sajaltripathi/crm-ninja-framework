package Brokenlinks;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLink {

    public static void main(String[] args) throws InterruptedException {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.get("https://facebook.com"); // Change URL if needed
        driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        // Find all links using findElements
        List<WebElement>  links = driver.findElements(By.tagName("a"));
        System.out.println(links);
        System.out.println("Total links found: " + links.size());

        // Loop through each link
        for (WebElement link : links) {

            String url = link.getAttribute("href");

            // Skip if href is null or empty
            if (url == null || url.isEmpty()) {
                System.out.println("URL is empty or null");
                continue;
            }

            try {
                // Create connection
                URL linkUrl = new URL(url);
                HttpURLConnection httpConn = (HttpURLConnection) linkUrl.openConnection();

                httpConn.setConnectTimeout(3000);
                httpConn.connect();

                int responseCode = httpConn.getResponseCode();

                // Check response
                if (responseCode >= 400) {
                    System.out.println(url + " ---> Broken Link (Response: " + responseCode + ")");
                } else {
                    System.out.println(url + " ---> Valid Link (Response: " + responseCode + ")");
                }

            } catch (Exception e) {
                System.out.println(url + " ---> Exception Occurred");
            }
        }

        driver.quit();
    }
}