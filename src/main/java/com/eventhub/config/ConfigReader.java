package com.eventhub.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private final static Properties props = new Properties();
    static{
        try{
          FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
          props.load(fis);
        }
        catch(IOException e){
            throw new IllegalStateException("Failed to load cofig properties",e);
        }
    }

    public static String getProperty(String key){
        String value = System.getProperty(key);
        if(value==null || value.isBlank()){
            value = props.getProperty(key);
        }

        if(value==null){
            throw new IllegalArgumentException(
                    "Property not found: " + key);
        }
        return value.trim();
    }


}
