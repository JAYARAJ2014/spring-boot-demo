package spring.demo.services;

import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import spring.demo.config.TimeServiceConfig;
import spring.demo.models.RawTimeServiceResponse;

@Service
@Qualifier("TimeService")
public class TimeService implements TimeServiceInterface {

    private final TimeServiceConfig config;

    public TimeService(TimeServiceConfig config) {
        this.config = config;
        
    }

    @Override
    public String getCurrentTime(String timeZone) throws UnirestException {
        System.out.println("timeZone Passed in " + timeZone);
        String url = config.getBaseUrl() +"/" + config.getContinent() + "/" + timeZone;
        System.out.println("URL is " + url);
      HttpResponse<RawTimeServiceResponse> response =   Unirest.get(url).asObject(RawTimeServiceResponse.class);
      return response.getBody().getUtc_datetime();
    }
}
