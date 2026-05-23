package com.saldanha.book_manager.service;

import com.saldanha.book_manager.entity.User;
import com.saldanha.book_manager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){this.userRepository=userRepository;}

    public List<User> listUsers(){
        return userRepository.findAll();
    }

    public User getUserById(UUID userId){
        return userRepository.findByUserId(userId);
    }

    public void createUser(User user){
        userRepository.save(user);
    }

    public void putUser(User user){
        userRepository.save(user);
    }

    public void deleteUser(UUID userId){
        User user = userRepository.findByUserId(userId);
        userRepository.delete(user);//depois ver de lançar exception se nao existe tlvz
    }

}
