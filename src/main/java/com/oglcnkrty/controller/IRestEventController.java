package com.oglcnkrty.controller;

import com.oglcnkrty.dto.DtoEvent;
import com.oglcnkrty.dto.DtoIUEvent;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IRestEventController {
    public ResponseEntity<DtoEvent> add(DtoIUEvent event);

    public ResponseEntity<List<DtoEvent>> getAllEvents();
}
