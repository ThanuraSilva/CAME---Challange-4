package com.thanu.came.challange4api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PersonDTO implements Serializable {
    private String id;
    private String name;
    private String language;
    private String bio;
    private String version;
}
