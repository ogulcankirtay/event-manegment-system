package com.oglcnkrty.mapper;

import com.oglcnkrty.dto.DtoIUParticipant;
import com.oglcnkrty.dto.DtoParticipant;
import com.oglcnkrty.entity.Participant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {

    Participant toParticipant(DtoParticipant dtoParticipant);

    DtoParticipant toDtoParticipant(Participant participant);

    Participant toDtoIUParticipant(DtoIUParticipant dtoIUParticipant);

    List<DtoParticipant> toDtoParticipants(List<Participant> participants);
}
