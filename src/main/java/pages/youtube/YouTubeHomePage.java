package pages.youtube;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YouTubeHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public YouTubeHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Open YouTube
    public void open() {
        driver.get("https://www.youtube.com");
    }

    // Search song using ENTER (safer than search button)
    public void searchSong(String song) {
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("search_query"))
        );
        searchBox.clear();
        searchBox.sendKeys(song + Keys.ENTER);
    }

    // Play first video from search results
    public void playFirstVideo() {
        WebElement firstVideo = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("ytd-video-renderer a#thumbnail")
                )
        );
        firstVideo.click();
    }

    // Wait for specified seconds
    public void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Click Next video (stable with JS click)
    public void playNextVideo() {
        // Move mouse to show controls
        Actions actions = new Actions(driver);
        actions.moveByOffset(300, 300).perform();

        WebElement nextBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a.ytp-next-button"))
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", nextBtn);

        // Wait a few seconds for next video to load
        waitForSeconds(3);
    }
   // Pause video
public void pauseVideo() {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("document.querySelector('video').pause();");
}

// Resume video
public void playVideo() {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("document.querySelector('video').play();");
}

// Set volume (0-100)
public void setVolume(int percent) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("document.querySelector('video').volume = arguments[0]/100;", percent);
}

// Like the video
public void likeVideo() {
    WebElement likeBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("ytd-toggle-button-renderer:nth-of-type(1) button"))
    );
    likeBtn.click();
}

// Play second search result
public void playSecondVideo() {
    WebElement secondVideo = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("(//ytd-video-renderer//a[@id='thumbnail'])[2]"))
    );
    secondVideo.click();
}



}
