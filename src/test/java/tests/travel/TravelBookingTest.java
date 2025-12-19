package tests.travel;

import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.travel.TravelHomePage;

public class TravelBookingTest extends BaseTest {

    @Test
    public void openAndBookHotel() {
        // Initialize page
        TravelHomePage travel = new TravelHomePage(driver);

        // Open Booking.com
        travel.open();
  

travel.open();
travel.searchDestination("London");
travel.selectCheckInAndCheckOut(); // today + 2 days
travel.clickSearch();

assert travel.isResultAvailable() : "No available flights/hotels found!";

    }
}
