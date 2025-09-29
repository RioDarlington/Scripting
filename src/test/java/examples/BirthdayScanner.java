package examples;

import utils.BirthdayCalculator;
import java.time.LocalDate;
import java.util.Date;
import static utils.Print.print;
import static utils.Print.prompt;
import static utils.Time.sleep;

public class BirthdayScanner
{

    public static void main(String[] args)
    {
        BirthdayCalculator birthdayCalculator = new BirthdayCalculator();
        birthdayCalculator.go();
    }
}
