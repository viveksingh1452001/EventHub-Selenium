package com.eventhub.utilities;

import java.util.UUID;

public class TestDataProviderData {
    public static String generateEmail(){
        return "qa"+UUID.randomUUID()+"@gmail.com";
    }
    public static String generatePassword(){
        return "Test@1"+UUID.randomUUID().toString().substring(0,8);
    }
}
