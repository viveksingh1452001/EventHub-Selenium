package com.eventhub.dataproviders;

import com.eventhub.models.LoginData;
import com.eventhub.models.RegistrationData;
import com.eventhub.utilities.JsonUtils;
import com.eventhub.utilities.TestDataProviderData;
import org.testng.annotations.DataProvider;

import java.io.IOException;


public class TestDataProvider {

    @DataProvider(name = "invalidEmails", parallel = true)
    public static LoginData[] invalidEmails() throws IOException {
        return JsonUtils.getData("InvalidEmailFormat.json",LoginData[].class);
    }

    @DataProvider(name="invalidCred", parallel = true)
    public static LoginData[] invalidCred() throws IOException {
        return JsonUtils.getData("InvalidEmailPasswordCred.json",LoginData[].class);
    }

    @DataProvider(name="validRegistrationData")
    public static RegistrationData[] validregistrationData(){
        String email = TestDataProviderData.generateEmail();
        String password= TestDataProviderData.generatePassword();
        return new RegistrationData[]{
                new RegistrationData(email,password,password)
        };
    }
}
