package com.JWTAuthentication.JWTAuthentication.request;

import lombok.Data;

@Data
public class WeatherRequest {
    private String Id;
    private String city;
    private String temprature;
}
