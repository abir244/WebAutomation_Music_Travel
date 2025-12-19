package pages.travel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TravelHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By destinationInput = By.cssSelector("input[name='ss']");
    private By autocompleteList = By.cssSelector(".c-autocomplete__list li");
    private By calendarOpen = By.cssSelector("div[data-testid='date-field-start']");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By firstResultCard = By.cssSelector("div[data-testid='property-card']");
    private By resultTitle = By.cssSelector("h2[data-testid='title']");

    public TravelHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
    }

    // Open Booking.com homepage
    public void open() {
        driver.get("https://www.booking.com");
    }

    // Search for a destination
    public void searchDestination(String city) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(destinationInput));
        input.click();
        input.clear();
        input.sendKeys(city);

        wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteList));
        input.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
    }

    // Select check-in and check-out dates (today + 2 days)
    public void selectCheckInAndCheckOut() {
        driver.findElement(calendarOpen).click();
        LocalDate checkIn = LocalDate.now();
        LocalDate checkOut = checkIn.plusDays(2);

        selectDate(checkIn);
        selectDate(checkOut);
    }

    // Helper method to select a specific date in the calendar
    private void selectDate(LocalDate date) {
        String formattedDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("td[data-date='" + formattedDate + "']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateElement);
        dateElement.click();
    }

    // Click search button
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    // Check if results are visible (available flights/hotels)
    public boolean isResultAvailable() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(resultTitle));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
