package com.SpringBoot.journalApp.repository;

import com.SpringBoot.journalApp.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

//this repository class directly interacts with the database
public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
}
