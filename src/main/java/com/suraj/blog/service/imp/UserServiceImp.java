package com.suraj.blog.service.imp;

import com.suraj.blog.entity.User;
import com.suraj.blog.exception.ResourceNotFoundException;
import com.suraj.blog.repository.UserRepository;
import com.suraj.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public User createUser(User user) {

        return userRepository.save(user);
    }

    @Override
    public User updateUser(User user, Integer id) {

        User user1 = userRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("User", "Userid ", id));

        user1.setName(user.getName());
        user1.setEmail(user.getEmail());
        user1.setPassword(user.getPassword());
        user1.setAbout(user.getAbout());
        return userRepository.save(user1);
    }

    @Override
    public User getUserbyId(Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "Userid ", id));
    }

    @Override
    public List<User> getAllUser() {
        return this.userRepository.findAll();
    }

    @Override
    public void deleteUser(Integer id) {

        User user1 = userRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("User", "Userid ", id));

        this.userRepository.delete(user1);

    }
}
