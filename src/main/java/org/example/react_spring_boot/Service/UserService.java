package org.example.react_spring_boot.Service;

import org.example.react_spring_boot.Entity.User;
import org.example.react_spring_boot.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User user) {

            Optional<User> existingEmail = userRepository.findByUsername(user.getEmail());
            Optional<User> existingUsername = userRepository.findByUsername(user.getUsername());
            if(existingEmail.isPresent()){
                System.out.println("User already exists with this email");
            }
            if(existingUsername.isPresent()){
                System.out.println("User already exists with this email");
            }
          return  userRepository.save(user);
    }
}
