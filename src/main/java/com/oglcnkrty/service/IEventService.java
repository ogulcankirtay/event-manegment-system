package com.oglcnkrty.service;

import com.oglcnkrty.dto.DtoEvent;
import com.oglcnkrty.dto.DtoIUEvent;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IEventService {

    public DtoEvent add(DtoIUEvent event);

    public List<DtoEvent> getAllEvents();

}
