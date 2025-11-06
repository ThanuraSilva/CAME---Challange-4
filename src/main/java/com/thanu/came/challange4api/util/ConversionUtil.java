package com.thanu.came.challange4api.util;

import com.thanu.came.challange4api.dto.PersonDTO;
import com.thanu.came.challange4api.entity.Person;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ConversionUtil {
    private final ModelMapper modelMapper;

    // Person
    public List<PersonDTO> getAllPersonsDTOList(List<Person> persons) {
        return modelMapper.map(persons, new TypeToken<List<PersonDTO>>(){}.getType());
    }
    public Person toPersonEntity(PersonDTO personDTO) {
        return modelMapper.map(personDTO, Person.class);
    }
}
