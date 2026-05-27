package utilities;

import java.time.LocalDate;
import java.time.Period;

public class DateValidator {
    public static boolean isThreeMonthsPassed(LocalDate lastDonationDate) {
        if (lastDonationDate == null) return true;
        return Period.between(lastDonationDate, LocalDate.now()).toTotalMonths() >= 3;
    }
}