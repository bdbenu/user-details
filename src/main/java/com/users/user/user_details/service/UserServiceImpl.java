package com.users.user.user_details.service;

import com.users.user.user_details.model.Users;

import com.users.user.user_details.repo.UserRepositary;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepositary userRepositary;

    @Retry(name="dbRetry")
    @CircuitBreaker(name="dbCircuit", fallbackMethod="fallbackUser")
    public Users createUser(Users users) {

        Optional<Users> byId = userRepositary.findById(users.getUser_id());
        if(byId.isPresent()){
            return  byId.get();
        }

        return userRepositary.save(users);
    }
    public User fallbackUser(User user, Exception ex){
        throw new RuntimeException("Database unavailable");
    }

    @Override
    public List<Users> getUsers() {
        return userRepositary.findAll();
    }

    @Override
    public Users getUserById(Integer user_id) {
        Optional<Users> byId = userRepositary.findById(user_id);
        if(byId.isPresent()){
            return  byId.get();
        }
        return null;
    }
}
