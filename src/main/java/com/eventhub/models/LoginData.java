package com.eventhub.models;

public record LoginData(
        String email,
        String password,
        String expectedError
) {}
