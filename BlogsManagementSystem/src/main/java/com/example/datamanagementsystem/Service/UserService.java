package com.example.datamanagementsystem.Service;

import com.example.datamanagementsystem.Model.User;
import com.example.datamanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }

    public Boolean updateUser(Integer id, User user){
        User old = userRepository.findUserById(id);
        if(old == null)
            return false;

        old.setUsername(user.getUsername());
        old.setPassword(user.getPassword());
        old.setEmail(user.getEmail());

        userRepository.save(old);
        return true;
    }

    public Boolean deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user == null)
            return false;

        userRepository.delete(user);
        return true;
    }
}
