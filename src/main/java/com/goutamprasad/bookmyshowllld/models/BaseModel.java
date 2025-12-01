package com.goutamprasad.bookmyshowllld.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@MappedSuperclass
public class BaseModel {
    @Id
    //TODO: check how can i use UUIDV7 here
    @GeneratedValue(strategy = GenerationType.IDENTITY) // this is used for auto incremement
    private Long id;

    private Date createdAt;

    private Date lastModifiedAt;
}