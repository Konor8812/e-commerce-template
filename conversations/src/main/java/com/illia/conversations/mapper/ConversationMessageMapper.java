package com.illia.conversations.mapper;

import com.illia.conversations.model.dto.ConversationMessageDTO;
import com.illia.conversations.model.entity.ConversationMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConversationMessageMapper {

    ConversationMessageDTO toDto(ConversationMessage entity);

    @Mapping(target = "deleted", ignore = true)
    ConversationMessage toEntity(ConversationMessageDTO dto);

    List<ConversationMessageDTO> toMessageDtoList(List<ConversationMessage> entities);

    List<ConversationMessage> toMessageEntityList(List<ConversationMessageDTO> dtos);

}
