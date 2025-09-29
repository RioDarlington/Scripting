package examples;

import utils.Stopwatch;
import utils.Time;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeWriter
{
    public static void main(String[] args)
    {
        SimpleDateFormat monthDayYear = new SimpleDateFormat("E MM/dd/yyyy HH:mm:ss:SSS z");
        SimpleDateFormat dayMonthYear = new SimpleDateFormat("E dd/MM/yyyy HH:mm:ss:SSS z");

        String todaysDate1 = monthDayYear.format(new Date());
        String todaysDate2 = dayMonthYear.format(new Date());
        System.out.println(todaysDate1);
        System.out.println(todaysDate2);

        Stopwatch stopwatch = new Stopwatch();
        stopwatch.start();
        stopwatch.stop();
        stopwatch.duration();

        Time.christmas();
    }


}
