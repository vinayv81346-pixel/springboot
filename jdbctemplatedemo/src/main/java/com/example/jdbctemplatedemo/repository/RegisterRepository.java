package com.example.jdbctemplatedemo.repository;

import com.example.jdbctemplatedemo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RegisterRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int createUser(User user) {
        String sql = "INSERT INTO users(fullname,email,password,phone,gender,hobbies,country,dob) VALUES(?,?,?,?,?,?,?,?)";

        // Convert List<String> hobbies into a comma-separated string
        String hobbies = String.join(",", user.getHobbies());

        return jdbcTemplate.update(sql,
                user.getFullName(),
                user.getEmail(),
                user.getPassword(),   // hash before saving!
                user.getPhone(),
                user.getGender(),
                hobbies,              // now a string, not a List
                user.getCountry(),
                user.getDob()
        );
    }
}