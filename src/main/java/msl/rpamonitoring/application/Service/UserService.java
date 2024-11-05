package msl.rpamonitoring.application.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.UserDto;
import msl.rpamonitoring.application.Entity.User;
import msl.rpamonitoring.application.Repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;


    // Create User Function.
    public User createUser(UserDto userDto){

        userRepository.findByEmail(userDto.getEmail())
        .ifPresent(existingUser -> {
            throw new RuntimeException("User already exists with this email: " + userDto.getEmail());
        });

        User user = new User();

        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAdmin(userDto.isAdmin());
        user.setMobileNumber(userDto.getMobileNumber());
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setRole(userDto.getRole());

        return userRepository.save(user);


    }

}
