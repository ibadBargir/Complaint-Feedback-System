package com.complaintfeedback.config;

import org.springframework.boot.CommandLineRunner;

import com.complaintfeedback.enums.Role;
import com.complaintfeedback.service.UserService;

public class DataSeeder implements CommandLineRunner {


    private final UserService users;

   
    public DataSeeder(UserService users) {
        this.users = users;
    }

    @Override
    public void run(String... args) {
        users.findByEmail("admin@cfms.com").orElseGet(() ->
            users.register("Admin","admin@cfms.com","admin123", Role.ADMIN)
        );
        users.findByEmail("user@cfms.com").orElseGet(() ->
            users.register("User","user@cfms.com","user123", Role.CUSTOMER)
        );
        users.findByEmail("agent@cfms.com").orElseGet(() ->
            users.register("Agent","agent@cfms.com","agent123", Role.AGENT)
        );
    }
}