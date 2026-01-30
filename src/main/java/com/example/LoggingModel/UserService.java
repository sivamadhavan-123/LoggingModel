package com.example.LoggingModel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private static final Logger logger= LoggerFactory.getLogger(UserService.class);
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    public void createUser(User user) {
        logger.info("Creating user {}",user.getUserName());
        userRepo.save(user);
    }

    public List<User> getUser() {
        logger.debug("fetching all user");
        return userRepo.findAll();
    }

}
