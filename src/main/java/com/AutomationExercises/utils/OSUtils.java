package com.AutomationExercises.utils;

import com.AutomationExercises.utils.DataReader.PropertyReader;
import org.apache.commons.compress.compressors.gzip.GzipParameters;

// Operation System
public class OSUtils {
    public enum OS {WINDOWS, MAC , LINUX , OTHER}
    public static OS getCurrentOS(){
        String os = PropertyReader.getProperty("os.name").toLowerCase();
        if(os.contains("win"))return OS.WINDOWS;
        if(os.contains("mac"))return OS.MAC;
        if(os.contains("linux"))return OS.LINUX;
        return OS.OTHER;
    }
}
