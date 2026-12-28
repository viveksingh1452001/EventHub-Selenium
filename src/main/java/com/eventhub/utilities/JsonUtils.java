package com.eventhub.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T getData(String fileName, Class<T> type)throws IOException{
        try (InputStream input = JsonUtils.class.getClassLoader().getResourceAsStream("testdata/"+fileName)){
            if(input==null){
                throw new IOException("file not found"+fileName);
            }
            return mapper.readValue(input,type);
        }
    }
}
