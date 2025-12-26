package com.SpringBoot.journalApp.repository;

import com.SpringBoot.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

//this repository class directly interacts with the database
public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUsername(String username);
    public void deleteByUsername(String username);
}
