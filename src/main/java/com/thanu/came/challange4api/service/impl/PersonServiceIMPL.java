package com.thanu.came.challange4api.service.impl;

import com.thanu.came.challange4api.dao.PersonDao;
import com.thanu.came.challange4api.dto.PersonDTO;
import com.thanu.came.challange4api.entity.Person;
import com.thanu.came.challange4api.exceptions.DataNotFoundException;
import com.thanu.came.challange4api.service.PersonService;
import com.thanu.came.challange4api.util.ConversionUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class PersonServiceIMPL implements PersonService {
    @Value("${personUrl}")
    private String personDataURL;
    private final WebClient webClient;
    private final PersonDao personDao;
    private final ConversionUtil conversionUtil;

    @Override
    public List<PersonDTO> getAllPersons() throws DataNotFoundException {
        var personDetails = webClient.get()
                .uri(personDataURL)
                .retrieve()
                .bodyToFlux(PersonDTO.class)
                .collectList()
                .block();
        if (personDetails == null) {
            throw new DataNotFoundException("No persons found and cannot save");
        }
        return getAllPersonsFromDB(personDetails);
    }
    private List<PersonDTO> getAllPersonsFromDB(List<PersonDTO> personDTOList) {
        System.out.println("Fetched "+personDTOList.size()+ " Records");
       for (PersonDTO personDTO : personDTOList) {
           personDao.save(conversionUtil.toPersonEntity(personDTO));
       }
        System.out.println("Saved "+personDTOList.size()+ " Records to the DB");
        var allPersons = personDao.findAll();
        System.out.println("Get "+allPersons.size()+" records from the DB");
        return conversionUtil.getAllPersonsDTOList(allPersons);
    }
}
