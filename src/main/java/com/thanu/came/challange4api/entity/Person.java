package com.thanu.came.challange4api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "person")
public class Person {
    @Id
    private String id;
    private String name;
    private String language;
    @Column(columnDefinition = "LONGTEXT")
    private String bio;
    private Double version;
}
