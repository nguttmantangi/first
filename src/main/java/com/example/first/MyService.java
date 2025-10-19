package com.example.first;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private KafkaMessageProducer kafkaMessageProducer;

    public User getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }

    public User findByUserName(String username) {
        return userRepository.findByUsername(username);
    }

    public List<User> getUsersWithPasswordGreaterThan(Integer threshold) {
        List<User> users = userRepository.findByPasswordGreaterThan(threshold);
        users.stream().forEach(u -> kafkaMessageProducer.produceMessage(u.getId(), u.getUsername()));
        return users;
    }
}
