package com.example.SampleDbConAWS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SampleDbConAWS.model.UserDb;

@Repository
public interface UserDbRepository extends JpaRepository<UserDb, Long> {

}
