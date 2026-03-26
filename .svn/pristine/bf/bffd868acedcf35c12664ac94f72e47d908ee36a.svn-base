package com.telcel.gscrm.dicrm.sertec.util;

public class Util {

	
	public static boolean isValidIp(final String ip)
    {
        boolean correctFormat = ip.matches("^[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}$");
 
        if (correctFormat)
        {
            boolean validIp = true;
 
            String [] values = ip.split("\\.");
            for (int k = 0; k < values.length; ++k)
            {
                short v = Short.valueOf(values[k]).shortValue();
                if ((v < 0) || (v > 255))
                {
                    validIp = false;
                    break;
                }
            }
 
            return validIp;
        }
 
        return false;
    }
}
