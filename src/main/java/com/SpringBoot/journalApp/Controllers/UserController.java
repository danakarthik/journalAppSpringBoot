package com.SpringBoot.journalApp.Controllers;

import com.SpringBoot.journalApp.Entity.JournalEntry;
import com.SpringBoot.journalApp.Entity.User;
import com.SpringBoot.journalApp.Service.JournalEntryService;
import com.SpringBoot.journalApp.Service.UserService;
import com.SpringBoot.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

   /* @GetMapping
    public List<User> getAll()
    {
        return userService.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody User user)
    {
        userService.saveEntry(user);
    }

    */
    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User UserInDb = userService.findByUserName(user.getUsername());
        if(UserInDb!=null)
        {
            UserInDb.setUsername(user.getUsername());
            UserInDb.setPassword(user.getPassword());
            userService.saveNewEntry(UserInDb);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteEntryByid() {
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUsername(authentication.getName());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
