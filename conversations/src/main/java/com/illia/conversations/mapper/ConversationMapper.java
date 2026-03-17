package com.illia.conversations.mapper;

import com.illia.conversations.model.dto.ConversationDTO;
import com.illia.conversations.model.entity.Conversation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConversationMapper {

    ConversationDTO toDto(Conversation entity);

    @Mapping(target = "deleted", ignore = true)
    Conversation toEntity(ConversationDTO dto);

    List<ConversationDTO> toDtoList(List<Conversation> entities);

    List<Conversation> toEntityList(List<ConversationDTO> dtos);


}
