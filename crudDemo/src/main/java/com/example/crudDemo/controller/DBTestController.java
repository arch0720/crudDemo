/*
package com.example.crudDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/db")
public class DBTestController {
    @Autowired
    private MongoTemplate template;
    @GetMapping("/test")
    public String test(){
        try{

            String dbName=template.getDb().getName();
            return "Mongodb connected: "+dbName;

        }catch (Exception e){

            return "Mongodb Connection failed"+e.getMessage();

        }

    }
}
*/
