package com.sadhik.demo.servcice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sadhik.demo.dto.UserDto;
import com.sadhik.demo.entity.UserEntity;
import com.sadhik.demo.repo.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public String createUser(UserDto user) {

        UserEntity entity = UserEntity.builder()
                .name(user.getName())
                .age(user.getAge())
                .build();

        if (entity != null) {
            userRepo.save(entity);
        }

        return "User Created Successfully";
    }

}
