package com.SpringBoot.journalApp.Service;

import com.SpringBoot.journalApp.Entity.JournalEntry;
import com.SpringBoot.journalApp.Entity.User;
import com.SpringBoot.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//here we write the business logic.....
//controller-->service-->repository-->

@Component
public class UserService  {
    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordencoder=new BCryptPasswordEncoder();
    public void saveUser(User user)
    {
        userRepository.save(user);
    }
    public void saveNewEntry(User user)
    {
        user.setPassword(passwordencoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        userRepository.save(user);
    }
    public List<User> getAll()
    {
        return userRepository.findAll();
    }
    public Optional<User> findById(ObjectId myid)
    {
        return userRepository.findById(myid);
    }
    public void deleteById(ObjectId myid)
    {
        userRepository.deleteById(myid);

    }
    public User findByUserName(String username)
    {
        return userRepository.findByUsername(username);
    }


}
