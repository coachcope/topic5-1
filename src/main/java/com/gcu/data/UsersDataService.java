package com.gcu.data;

import org.springframework.stereotype.Service;
import com.gcu.data.entity.UserEntity;

@Service
public class UsersDataService {

    private UsersRepository usersRepository;

    public UsersDataService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public UserEntity findByUsername(String username) {
        return usersRepository.findByUsername(username);
    }
}