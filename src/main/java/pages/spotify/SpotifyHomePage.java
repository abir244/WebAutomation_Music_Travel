package pages.spotify;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SpotifyHomePage {

    private WebDriver driver;

    private By searchBox =
            By.xpath("//input[@placeholder='What do you want to play?']");

    public SpotifyHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://open.spotify.com");
    }

    public void searchSong(String song) {
        driver.findElement(searchBox).sendKeys(song);
    }
}
