package com.vcube.authentication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vcube.authentication.model.Rider;
import com.vcube.authentication.repository.RiderRepo;

@Service
public class RiderService {

    @Autowired
    private RiderRepo repo;

//    @Autowired
//    private PasswordEncoder encoder;

    // 🔐 LOGIN METHOD
    public Rider login(Rider r) {

        Rider rider = repo.findByEmail(r.getEmail());

        if (r.getPassword().equals( rider.getPassword())) {
            return rider;
        }

        return null;
    }

    // 📝 REGISTER METHOD
    public Rider register(Rider r) {

        // encode password before saving

        System.out.println(r.getPassword());
        
        
        return repo.save(r);
    }

    // 🔓 ACCESS METHOD
    public String getAccess() {
        return "Welcome to Ride App 🚀";
    }
}