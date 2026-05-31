package manager;

import models.Car;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HelperCar extends HelperBase {
    public HelperCar(WebDriver wd) {

        super(wd);
    }

    public void openCarForm() {
        click(By.xpath("//a[text()=' Let the car work ']"));
    }

    public void fillCarForm(Car car) {
        type(By.id("pickUpPlace"), car.getLocation());
        click(By.xpath("//*[text()='OK']"));
        type(By.id("make"), car.getManufacture());
        type(By.id("model"), car.getModel());
        type(By.id("year"), car.getYear());
        select(By.id("fuel"), car.getFuel());
        type(By.id("seats"), String.valueOf(car.getSeats()));
        //type(By.id("seats"), car.getSeats()+"");
        type(By.id("class"), car.getCarClass());
        type(By.id("serialNumber"), car.getCarRegNumber());
        //type(By.id("price"), String.valueOf(car.getPrice()));
        type(By.id("price"), car.getPrice() + "");
        type(By.id("about"), car.getAbout());
    }

    private void select(By locator, String option) {
        Select select = new Select(wd.findElement(locator));
        // Gas
        //select.selectByIndex(5);
        //select.selectByValue("Gas");
        //select.selectByVisibleText(" Gas ");
        select.selectByValue(option);
    }

    public void submit() {
        click(By.xpath("//button[@type='submit']"));
    }

    public void searchCurrentMonth(String city, String dateFrom, String dateTo) {
        typeCity(city);
        click(By.id("dates"));
        //"5/29/2026", "5/31/2026"
        String from = dateFrom.split("/")[1];
        By fromLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + from + "']");

        click(fromLocator);
        String to = dateTo.split("/")[1];
        By toLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + to + "']");
        click(toLocator);
    }

    private void typeCity(String city) {
        type(By.id("city"), city);
        click(By.id("city-suggestions"));
    }

    public boolean isListOfCarsAppeared() {
        return isElementPresent(By.cssSelector("a.car-container"));
    }

    public void searchCurrentYear(String city, String dateFrom, String dateTo) {
        typeCity(city);
        click(By.id("dates"));
        //"8/15/2026", "11/7/2026"

        LocalDate now = LocalDate.now();
        System.out.println(now); //2026-05-28
        int year = now.getYear(); //2026
        int day = now.getDayOfMonth(); //28
        int month = now.getMonthValue(); //5

        LocalDate from = LocalDate.parse(dateFrom, DateTimeFormatter.ofPattern("M/d/yyyy")); //2026-08-15
        //LocalDate from1 = LocalDate.parse("2013:23/05", DateTimeFormatter.ofPattern("yyyy:dd/MM"));
        System.out.println(from);

        int difMonth = from.getMonthValue() - month;
        if (difMonth > 0) {
            clickNextMonthBtn(difMonth);
        }
        click(By.xpath("//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + from.getDayOfMonth() + "']"));

        LocalDate to = LocalDate.parse(dateTo, DateTimeFormatter.ofPattern("M/d/yyyy")); //2026-11-7

        difMonth = to.getMonthValue() - from.getMonthValue();
        if (difMonth > 0) {
            clickNextMonthBtn(difMonth);
        }
        click(By.xpath("//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + to.getDayOfMonth() + "']"));
    }

    private void clickNextMonthBtn(int difMonth) {
        for (int i = 0; i < difMonth; i++) {
            click(By.cssSelector(".rdrNextPrevButton.rdrNextButton"));
        }
    }

    public void searchAnyPeriodSuccess(String city, String dateFrom, String dateTo) {
        typeCity(city);
        click(By.id("dates"));

        LocalDate now = LocalDate.now(); //2026-05-31
        int year = now.getYear(); //2026
        int day = now.getDayOfMonth(); //31
        int month = now.getMonthValue(); //5

        LocalDate from = LocalDate.parse(dateFrom, DateTimeFormatter.ofPattern("M/d/yyyy"));
        LocalDate to = LocalDate.parse(dateTo, DateTimeFormatter.ofPattern("M/d/yyyy"));

        int difYear = 12 - month + from.getMonthValue();
        int difMonth = from.getMonthValue() - month;
        if ((from.getYear() - year) > 0) {
            clickNextMonthBtn(difYear);
        }
        if (difMonth > 0) {
        clickNextMonthBtn(difMonth);
        }
        click(By.xpath("//span[text()='" + from.getDayOfMonth() + "']"));

        difYear = 12 - from.getMonthValue() + to.getMonthValue();
        difMonth = to.getMonthValue() - from.getMonthValue();
        if ((to.getYear() - year) > 0) {
            clickNextMonthBtn(difYear);
        }
        if (difMonth > 0) {
        clickNextMonthBtn(difMonth);
        }
        click(By.xpath("//span[text()='" + to.getDayOfMonth() + "']"));
    }
}



