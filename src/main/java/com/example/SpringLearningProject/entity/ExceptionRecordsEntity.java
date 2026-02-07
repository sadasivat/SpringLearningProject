package com.example.SpringLearningProject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "exception_records")
public class ExceptionRecordsEntity implements Serializable {

    private static final long serialVersionUID = 6859118225189280092L;

    @EmbeddedId
    private ExceptionKey exceptionKey;

    @Column(name = "error_code")
    private String error_code;

    @Column(name = "error_description")
    private String error_description;

    @Column(name = "event")
    private String event;
}
