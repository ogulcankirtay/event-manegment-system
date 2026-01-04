package com.oglcnkrty.service.impl;

import com.oglcnkrty.dto.DtoEvent;
import com.oglcnkrty.dto.DtoIUEvent;
import com.oglcnkrty.entity.Event;
import com.oglcnkrty.mapper.EventMapper;
import com.oglcnkrty.repository.EventRepository;
import com.oglcnkrty.service.IEventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements IEventService {
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EventMapper eventMapper;

    @Override
    public DtoEvent add(DtoIUEvent event) {
        Event entity = eventMapper.toDtoIUEvent(event);

        Event savedEvent = eventRepository.save(entity);

        return eventMapper.toDtoEvent(savedEvent);
    }

    @Override
    public List<DtoEvent> getAllEvents() {
        List<Event> eventList = eventRepository.findAll();

        if (eventList.isEmpty()) {
            return List.of();
        }

        return eventMapper.toDtoEvents(eventList);
    }
}
