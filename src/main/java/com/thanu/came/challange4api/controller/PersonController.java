package com.thanu.came.challange4api.controller;

import com.thanu.came.challange4api.entity.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/persons")
@RequiredArgsConstructor
public class PersonController {

    @GetMapping
    public ResponseEntity<Person> getPersonsDetails(){

    }
}
