package com.thanu.came.challange4api.controller;

import com.thanu.came.challange4api.dto.PersonDTO;
import com.thanu.came.challange4api.entity.Person;
import com.thanu.came.challange4api.exceptions.DataNotFoundException;
import com.thanu.came.challange4api.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService  personService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PersonDTO>> getPersonsDetails(){
      try {
          return ResponseEntity.ok(personService.getAllPersons());
      }catch (DataNotFoundException ex){
          return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
      }catch (Exception ex){
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
      }
    }
}
