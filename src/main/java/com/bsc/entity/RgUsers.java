/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.bsc.entity;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;

/**
 *
 * @author pcnogayub
 */
@Serdeable
@MappedEntity("registered_users")
public class RgUsers {

    @Id
    @GeneratedValue
    private Integer rgUsersId;
    private String rgUsersName;
    private String rgUsersLastname;
    private String rgUsersRole;

    public RgUsers() {
    }

    public Integer getRgUsersId() {
        return rgUsersId;
    }

    public void setRgUsersId(Integer rgUsersId) {
        this.rgUsersId = rgUsersId;
    }

    public String getRgUsersName() {
        return rgUsersName;
    }

    public void setRgUsersName(String rgUsersName) {
        this.rgUsersName = rgUsersName;
    }

    public String getRgUsersLastname() {
        return rgUsersLastname;
    }

    public void setRgUsersLastname(String rgUsersLastname) {
        this.rgUsersLastname = rgUsersLastname;
    }

    public String getRgUsersRole() {
        return rgUsersRole;
    }

    public void setRgUsersRole(String rgUsersRole) {
        this.rgUsersRole = rgUsersRole;
    }

}
