package com.JWTAuthentication.JWTAuthentication.controller;

import com.JWTAuthentication.JWTAuthentication.model.Role;
import com.JWTAuthentication.JWTAuthentication.model.User;
import com.JWTAuthentication.JWTAuthentication.request.UserRequest;
import com.JWTAuthentication.JWTAuthentication.request.WeatherRequest;
import com.JWTAuthentication.JWTAuthentication.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
//@RequestMapping("/v1")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    List<WeatherRequest> weatherReport=new ArrayList<>();

    @PostMapping("/add-userDetails")
    public ResponseEntity<?> addUser(@RequestBody UserRequest user) {
        User addeduser=userService.adduser(convertoModel(user));
        System.out.println("User Name is :"+user.getUserName());
        return new ResponseEntity<>(addeduser, HttpStatus.CREATED);
    }

    @PostMapping("/weather/add")
    public List<WeatherRequest> addDetails(@RequestBody WeatherRequest req){
        weatherReport.add(req);
        return weatherReport;
    }
    
    @GetMapping("/weather/get/{city}")
    public WeatherRequest getmessage(@PathVariable("city") String city) {
        WeatherRequest weatherRequest = weatherReport.stream().filter(obj->obj.getCity().equalsIgnoreCase(city)).findFirst().get();
        return weatherRequest;
    }
    @DeleteMapping("/weather/delete/{city}")
    public WeatherRequest deleteMessage(@PathVariable("city") String city){
        WeatherRequest delrequest=null;
        for(WeatherRequest request:weatherReport){
            if(request.getCity().equalsIgnoreCase(city)){
                delrequest=request;
                int i = weatherReport.indexOf(request);
                weatherReport.remove(i);
            }
        }

        return delrequest;
    }

    public User convertoModel(UserRequest req) {
    	User user=new User();
    	user.setUserName(req.getUserName());
    	user.setPassword(req.getPassword());
        if(req.getRole().equalsIgnoreCase("ADMIN")){
            user.setRole(Role.ADMIN);
        }
        if(req.getRole().equalsIgnoreCase("USER")){
            user.setRole(Role.USER);
        }
		return user;
    	
    	
    }
}
