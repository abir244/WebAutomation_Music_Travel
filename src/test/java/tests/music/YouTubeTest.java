package tests.music;

import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.youtube.YouTubeHomePage;

public class YouTubeTest extends BaseTest {

    @Test
    void playAndControlVideo() {
        YouTubeHomePage youtube = new YouTubeHomePage(driver);

        youtube.open();
        youtube.searchSong("Shape of you ");
        youtube.playFirstVideo();

        youtube.waitForSeconds(5);  // watch 5 seconds

        youtube.pauseVideo();
        youtube.waitForSeconds(2);

        youtube.playVideo();
        youtube.waitForSeconds(3);

        youtube.setVolume(50);      // 50% volume
        youtube.likeVideo();        // like the video
        youtube.waitForSeconds(3);

        youtube.playNextVideo();    // play next video
        youtube.waitForSeconds(5);

        youtube.playSecondVideo();  // optionally play second search result
    }
}
