package com.oglcnkrty.mapper;

import com.oglcnkrty.dto.DtoEvent;
import com.oglcnkrty.dto.DtoIUEvent;
import com.oglcnkrty.entity.Event;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {ParticipantMapper.class, CommentMapper.class}
)
public interface EventMapper {

    Event toEvent(DtoEvent dtoEvent);

    DtoEvent toDtoEvent(Event event);

    Event toDtoIUEvent(DtoIUEvent dtoIUEvent);

    List<DtoEvent> toDtoEvents(List<Event> events);

}
