package utils;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

import static utils.Print.print;
import static utils.Print.prompt;
import static utils.Time.sleep;

public class BirthdayCalculator
{
    Scanner scanner;



    public BirthdayCalculator()
    {
        scanner = new java.util.Scanner(System.in);
    }

    public void go()
    {
        int day;
        int month;
        int year;
        Date currentYear = new Date();

        print("Hello i can tell you what day your birthday falls on each year!");
        sleep(1);
        print("When is your birthday?");
        prompt("Enter Day: ");
        day = scanner.nextInt();
        sleep(1);
        prompt("Enter Month: ");
        month = scanner.nextInt();
        sleep(1);
        while (true)
        {
            prompt("Enter The YEAR You Would Like To See: ");
            year = scanner.nextInt();
            sleep(1);
            LocalDate birthday = LocalDate.of(year, month, day);
            print("Working on it now...");
            sleep(1);

            int thisYear = currentYear.getYear();
            if ( year -1900 < thisYear)
            {
                print("Your "+ year +" Birthday was on a "+birthday.getDayOfWeek().toString().toLowerCase());
            }
            else
            {
                print("Your "+ year +" Birthday will be on a "+birthday.getDayOfWeek().toString().toLowerCase());
            }

        }
    }


}




//int year;
//print("Hello i can tell you what day your birthday falls on each year!");
//sleep(1);
//print("Which year would you like to know?");
//year = scanner.nextInt();
//LocalDate birthday = LocalDate.of(year, 02, 20);
//print("Ok working on it now...");
//sleep(2);
//print("Your "+ year +" Birthday will fall on a "+birthday.getDayOfWeek().toString().toLowerCase());