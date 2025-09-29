package utils;

import static java.lang.System.currentTimeMillis;


public class Stopwatch
{
    private long startTime;
    private long stopTime;

    public void start()
    {
        startTime = currentTimeMillis();
    }

    public void stop()
    {
        stopTime = currentTimeMillis();
    }

    public void duration()
    {
        System.out.println(stopTime - startTime);
    }


}
