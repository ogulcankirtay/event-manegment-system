package com.oglcnkrty.entity;

import com.oglcnkrty.enums.EventCategory;
import com.oglcnkrty.enums.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Event extends BaseModel {

    private String title;
    private String description;
    private String location;
    private String city;

    private EventCategory category;
    private EventStatus status;

    private LocalDateTime eventDate;

    private Integer capacity;

    private List<Participant> participants;

    private List<Comment> comments;
}
