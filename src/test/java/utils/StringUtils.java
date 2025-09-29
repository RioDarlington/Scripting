package utils;

import org.apache.commons.lang3.RandomStringUtils;
import static utils.Print.print;

public class StringUtils
{
    public static String getCurrentDirectory()
    {
        return System.getProperty("user.dir");
    }

}

