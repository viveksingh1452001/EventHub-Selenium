package com.eventhub.models;

public record RegistrationData (
        String email,
        String password,
        String confirmPassword
){
    @Override
    public String toString() {
        return "RegistrationData[email=" + email + "]";
    }
}
