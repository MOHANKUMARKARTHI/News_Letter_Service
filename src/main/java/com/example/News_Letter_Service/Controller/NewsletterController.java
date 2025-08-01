package com.example.News_Letter_Service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.News_Letter_Service.Model.Subscriber;
import com.example.News_Letter_Service.Repository.SubscriberRepository;
import com.example.News_Letter_Service.Service.EmailService;

import java.util.List;

@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {

    @Autowired
    private SubscriberRepository subscriberRepo;

    @Autowired
    private EmailService emailService;

    @PostMapping("/subscribe")
    public String subscribe(@RequestParam String email) {
        if (subscriberRepo.existsByEmail(email)) {
            return "Already Subscribed";
        }
        subscriberRepo.save(new Subscriber(email));
        return "Subscription Successful";
    }

    @GetMapping("/subscribers")
    public List<Subscriber> getAllSubscribers() {
        return subscriberRepo.findAll();
    }

    @PostMapping("/send")
    public String sendNewsletter(@RequestParam String subject, @RequestParam String message) {
        List<Subscriber> subscribers = subscriberRepo.findAll();
        for (Subscriber subscriber : subscribers) {
            emailService.sendNewsletter(subscriber.getEmail(), subject, message);
        }
        return "Newsletter Sent to All Subscribers";
    }
}
