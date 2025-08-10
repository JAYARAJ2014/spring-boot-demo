package spring.demo.services;


import com.mashape.unirest.http.exceptions.UnirestException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import spring.demo.models.User;

import java.time.LocalTime;
import java.util.*;

@Service
@Qualifier("UserService")
public class UserService implements UserServiceInterface {
    private final Map<String, User> userMap = new HashMap<>();
    private final TimeServiceInterface timeService ;

    public UserService(TimeServiceInterface timeService) {
        userMap.put("john", new User("John", "Doe", 1)) ;
        userMap.put("scott", new User("Scott", "Tiger", 2)) ;
        userMap.put("stephen", new User("Stephen", "Davis", 3)) ;

        this.timeService = timeService;
    }
    @Override
    public User getUser(String userName) {
       return userMap.get(userName.toLowerCase());
    }

    public List<User> getUsers() {
        return new ArrayList<>(userMap.values());
    }

    public void createUser(User user) {
        String timeAtTimeZone= String.valueOf(LocalTime.now());
        try {
            timeAtTimeZone= timeService.getCurrentTime("New_York");

        } catch (UnirestException e) {
            System.out.println("API Execution failed with error " + e.getMessage());
            System.out.println("Using LocalTime as fallback value");
        }

        user.setCreationTime(timeAtTimeZone);
        userMap.put(user.getFirstName().toLowerCase(), user);

    }

    public void deleteUser(String firstName) {
        return;
    }
}
