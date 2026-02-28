package com.bsc.service;

import java.util.List;
import java.util.stream.Collectors;

import com.bsc.entity.RgUsers;
import com.bsc.repository.RgUsersRepository;
import jakarta.inject.Singleton;

@Singleton
public class UserService {
   
    public List<RgUsers> FilterByParId( RgUsersRepository rgUsersRepository){
        // Get list from repository
        List<RgUsers> users = rgUsersRepository.findAll();

        return users.stream().filter(u -> u.getRgUsersId() % 2 == 0).collect(Collectors.toList());
    }
}
