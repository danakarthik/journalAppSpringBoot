package com.SpringBoot.journalApp.Service;

import com.SpringBoot.journalApp.Entity.JournalEntry;
import com.SpringBoot.journalApp.Entity.User;
import com.SpringBoot.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

//here we write the business logic.....
//controller-->service-->repository-->

@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username)
    {
        try {
            User user = userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntryList().add(saved);
            userService.saveUser(user);
        } catch (Exception e) {
            throw new RuntimeException("An error has been occured while saving the entry.",e);
        }

    }
    public void saveEntry(JournalEntry journalEntry)
    {
        journalEntryRepository.save(journalEntry);
    }
    public List<JournalEntry> getAll()
    {
        return journalEntryRepository.findAll();
    }
    public Optional<JournalEntry> findById(ObjectId myid)
    {
        return journalEntryRepository.findById(myid);
    }
    @Transactional
    public boolean deleteById(ObjectId myid, String username)
    {
        boolean removed=false;

        try {
            User user = userService.findByUserName(username);
             removed = user.getJournalEntryList().removeIf(x -> x.getId().equals(myid));
            if(removed)
            {
                userService.saveUser(user);
                journalEntryRepository.deleteById(myid);
            }

        }
        catch (Exception e)
        {
            System.out.println(e);
            throw new RuntimeException("An error occured while saving the entry.",e);
        }

        return removed;
    }


}
