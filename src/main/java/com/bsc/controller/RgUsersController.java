/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.bsc.controller;

import java.util.List;

import com.bsc.entity.RgUsers;
import com.bsc.repository.RgUsersRepository;
import com.bsc.service.UserService;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import jakarta.inject.Inject;

/**
 *
 * @author pcnogayub
 */
@Controller("/rgusers")
public class RgUsersController {

    @Inject
    private final RgUsersRepository rgUsersRepository;

    UserService us = new UserService();

    public RgUsersController(RgUsersRepository rgUsersRepository) {
        this.rgUsersRepository = rgUsersRepository;
    }

    @Get("users")
    public List<RgUsers> list() {
        return rgUsersRepository.findAll();
    }

    @Get("filters")
    public List<RgUsers> filterByParId(){
        return us.FilterByParId(rgUsersRepository);
    }
}