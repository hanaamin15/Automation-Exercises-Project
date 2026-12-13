package com.AutomationExercises.utils.DataReader;

import com.AutomationExercises.utils.Logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {

    //Load properties function to load all data from .properties file into system properties

    public static Properties loadProperties() {

        Properties properties;
        try {
            properties = new Properties();
            Collection<File> propertyFiles;
            propertyFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
            propertyFiles.forEach(file -> {
                try {
                    properties.load(FileUtils.openInputStream(file));
                } catch (Exception e) {
                   LogsManager.error("Error loading properties file: ");
                }
            });
            properties.putAll(System.getProperties());
            System.getProperties().putAll(properties);

        } catch (Exception e) {
            LogsManager.error("Error loading properties file: " );
            return null;
        }
        return properties;
    }

    public static String getProperty(String key) {

        try {
            return System.getProperty(key);
        } catch (Exception e) {
            LogsManager.error("Error loading property: " + key);
            return "";
        }
    }
}