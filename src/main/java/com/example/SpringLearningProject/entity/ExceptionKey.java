package com.example.SpringLearningProject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ExceptionKey implements Serializable {
    private static final long serialVersionUID = 1785152762017670857L;

    @Column(name = "request_id")
    private String request_id;

    @Column(name = "event_timestamp")
    private Timestamp event_timestamp;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExceptionKey that = (ExceptionKey) o;
        return request_id.equals(that.request_id) && event_timestamp.equals(that.event_timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(request_id, event_timestamp);
    }
}
