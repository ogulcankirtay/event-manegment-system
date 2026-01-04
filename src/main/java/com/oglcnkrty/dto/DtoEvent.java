package com.oglcnkrty.dto;

import com.oglcnkrty.enums.EventCategory;
import com.oglcnkrty.enums.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoEvent extends DtoBase {
    private String title;
    private String description;
    private String location;
    private String city;

    private EventCategory category;
    private EventStatus status;

    private LocalDateTime eventDate;

    private Integer capacity;

    private List<DtoParticipant> participants;
    private List<DtoComment> comments;
}
