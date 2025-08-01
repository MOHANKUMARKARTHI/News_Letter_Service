package com.example.News_Letter_Service.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.News_Letter_Service.Model.Subscriber;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {
    boolean existsByEmail(String email);
}
