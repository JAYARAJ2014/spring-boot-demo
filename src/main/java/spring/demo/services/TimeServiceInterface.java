package spring.demo.services;

import com.mashape.unirest.http.exceptions.UnirestException;

public interface TimeServiceInterface {
    String getCurrentTime(String timeZone) throws UnirestException;
}
