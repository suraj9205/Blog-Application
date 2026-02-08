package com.suraj.blog.service;

import com.suraj.blog.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {

    User createUser(User user);
    User updateUser(User user , Integer id);

    User getUserbyId(Integer id);

    List<User> getAllUser();

    void deleteUser(Integer id);
}
