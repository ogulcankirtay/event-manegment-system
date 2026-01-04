package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.IRestEventController;
import com.oglcnkrty.dto.DtoEvent;
import com.oglcnkrty.dto.DtoIUEvent;
import com.oglcnkrty.service.IEventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/event")
public class RestEventControllerImpl implements IRestEventController {

    @Autowired
    IEventService eventService;

    @PostMapping("/add")
    @Override
    public ResponseEntity<DtoEvent> add(@Valid @RequestBody DtoIUEvent event) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(eventService.add(event));
    }

    @GetMapping("/getAll")
    @Override
    public ResponseEntity<List<DtoEvent>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }
}
