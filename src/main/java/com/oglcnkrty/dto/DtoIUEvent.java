package com.oglcnkrty.dto;

import com.oglcnkrty.enums.EventCategory;
import com.oglcnkrty.enums.EventStatus;
import jakarta.validation.constraints.NotNull;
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
public class DtoIUEvent {
    @NotNull
    private String title;
    @NotNull
    private String description;
    @NotNull
    private String location;
    @NotNull
    private String city;
    @NotNull
    private EventCategory category;
    @NotNull
    private EventStatus status;
    @NotNull
    private LocalDateTime eventDate;
    @NotNull
    private Integer capacity;
    @NotNull
    private List<String> participantsId;
    @NotNull
    private List<String> commentsId;
}
