package com.AutomationExercises.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeManager {
    //this used in :screenshots - logs - reports
    public static String getTimeStamp(){
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
    // unique timestamp for each data
    public static String getSimpleTimeStamp (){
        // return time stamp in numbers only
        return Long.toString(System.currentTimeMillis()) ;
    }


    public static void main(String[] args){
        System.out.println(getSimpleTimeStamp());
    }
}
