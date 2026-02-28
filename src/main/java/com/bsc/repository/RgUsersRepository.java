/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.bsc.repository;

import com.bsc.entity.RgUsers;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;

/**
 *
 * @author pcnogayub
 */
@JdbcRepository(dialect = Dialect.MYSQL)
public interface RgUsersRepository extends CrudRepository<RgUsers, Integer> {

}
