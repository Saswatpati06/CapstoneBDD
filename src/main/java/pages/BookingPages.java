package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class BookingPages { 
    private final WebDriver driver;
    private final WebDriverWait wait;

    public BookingPages(WebDriver driver) {
        this.driver = driver;
        this.wait  = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHome() {
        driver.get("https://www.booking.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ss")));
    }

    public void searchDestination(String city) {
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.name("ss")));
        search.clear();
        search.sendKeys(city);
    }

    public void openDates() {
        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-testid='searchbox-dates-container']")));
        dateField.click();
    }

    public void selectDate(String aria) {
        WebElement date = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@aria-label='" + aria + "']")));
        date.click();
    }

    public void submitSearch() {
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        submit.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@data-component='arp-search-results'] | //div[@data-testid='property-card']")));
    }

    public void applyAnyAvailableFilterAndSortLowToHigh() {
        // Apply a filter if available
        try {
            WebElement filter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for=':rq:']//span[contains(@class,'fc70cba028')]//*[name()='svg']")));
            filter.click();
        } catch (Exception ignored) { /* filter may not exist */ }

        WebElement sortBy = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='a9918d47bf']")));
        sortBy.click();

        WebElement lowToHigh = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@aria-label='Property rating (low to high)']//div[contains(@class,'aa225776f2')]")));
        lowToHigh.click();

        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public void openKnownHotelDetailsUrl() {
    	driver.get("https://www.booking.com/hotel/in/sagorika-stay-near-kashi-vishwanath-temple-fully-air.html?aid=304142&checkin=2025-09-18&checkout=2025-09-19&group_adults=2&no_rooms=1&group_children=0");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hp_book_now_button")));
    }

    public void clickReserve() {
        WebElement reserve = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@id='hp_book_now_button']//span[normalize-space()='Reserve']")));
        reserve.click();
    }

    public void selectOneRoomDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//select[contains(@id,'hprt_nos_select_')]")));
        new Select(dropdown).selectByIndex(0); // select first available option
    }

    public void openKnownBookingUrl() {
    	driver.get("https://secure.booking.com/book.html?hotel_id=14206565&aid=304142&checkin=2025-09-18&checkout=2025-09-19&room1=A%2CA&no_rooms=1&group_adults=2&group_children=0");


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));
    }

    public void fillGuestDetails(String first, String last, String mail, String phoneCssId) {
        driver.findElement(By.name("firstname")).sendKeys(first);
        driver.findElement(By.name("lastname")).sendKeys(last);
        driver.findElement(By.name("email")).sendKeys(mail);
        driver.findElement(By.cssSelector("input[id='" + phoneCssId + "']")).sendKeys("9556959930");
    }

    public void continueAndSubmit() {
        // Continue button
        try {
            driver.findElement(By.xpath("//span[@class='bui-button_text js-button_text']")).click();
        } catch (Exception ignored) {}

        // Submit booking
        try {
            WebElement book = driver.findElement(By.xpath("//button[@name='book']"));
            book.click();
        } catch (Exception ignored) {}
    }
}
