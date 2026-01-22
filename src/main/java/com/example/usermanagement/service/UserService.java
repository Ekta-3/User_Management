package com.example.usermanagement.service;

import com.example.usermanagement.entity.User;
import com.example.usermanagement.exception.UserAlreadyExistsException;
import com.example.usermanagement.exception.UserNotFoundException;
import com.example.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import javax.swing.plaf.PanelUI;
import java.util.List;


@Service
public class UserService {

    private  final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(User user){

        if(userRepository.existsByMobileNumber(user.getMobileNumber())){
            throw  new UserAlreadyExistsException("duplicate mobile number");
        }
        if(userRepository.existsByUserName(user.getUserName())){
            throw new UserAlreadyExistsException("duplicate user name");
        }
        if(userRepository.existsByEmailId(user.getEmailId())){
            throw new UserAlreadyExistsException("duplicate email id");
        }

        return  userRepository.save(user);
    }

    public List<User> findAllUser(){
        return userRepository.findAll();
    }

    public void deleteUser(Long id){
        if(!userRepository.existsById(id)){
            throw new UserNotFoundException("User is not present");
        }
         userRepository.deleteById(id);
         return;
    }

    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found"));
    }

    public User updateUser(Long id, User updatedUser){
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));


        String existingEmail = existingUser.getEmailId();
        String updatedEmail = updatedUser.getEmailId();
        if (existingEmail != null && updatedEmail != null 
                && !existingEmail.equals(updatedEmail) 
                && userRepository.existsByEmailId(updatedEmail)) {
            throw new UserAlreadyExistsException("duplicate email id");
        }

        String existingUserName = existingUser.getUserName();
        String updatedUserName = updatedUser.getUserName();
        if (existingUserName != null && updatedUserName != null 
                && !existingUserName.equals(updatedUserName) 
                && userRepository.existsByUserName(updatedUserName)) {
            throw new UserAlreadyExistsException("duplicate user name");
        }


        String existingMobile = existingUser.getMobileNumber();
        String updatedMobile = updatedUser.getMobileNumber();
        if (existingMobile != null && updatedMobile != null 
                && !existingMobile.equals(updatedMobile) 
                && userRepository.existsByMobileNumber(updatedMobile)) {
            throw new UserAlreadyExistsException("duplicate mobile number");
        }


        existingUser.setUserName(updatedUser.getUserName());
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setMobileNumber(updatedUser.getMobileNumber());
        existingUser.setEmailId(updatedUser.getEmailId());
        existingUser.setAddress1(updatedUser.getAddress1());
        existingUser.setAddress2(updatedUser.getAddress2());

        return userRepository.save(existingUser);
    }
}


