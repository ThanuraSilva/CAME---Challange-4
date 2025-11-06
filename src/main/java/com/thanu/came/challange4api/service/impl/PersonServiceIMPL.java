package com.thanu.came.challange4api.service.impl;

import com.thanu.came.challange4api.dto.PersonDTO;
import com.thanu.came.challange4api.service.PersonService;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public class PersonServiceIMPL implements PersonService {
    @Value("${personUrl}")
    private String personDataURL;

    @Override
    public List<PersonDTO> getAllPersons() {

    }
}
