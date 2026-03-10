package com.users.user.user_details.service;

import com.users.user.user_details.model.Users;

import java.util.List;

public interface UserService {

    public Users createUser(Users users);
    public List<Users> getUsers();
    public Users getUserById(Integer user_id);
}
