package com.illia.auth.mapper;


import com.illia.auth.model.UserDTO;
import com.illia.auth.model.entity.User;
import com.illia.auth.model.request.AddUserRequest;
import com.illia.auth.model.request.UpdateProductRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    UserDTO toDto(User product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "addedOn", ignore = true)
    @Mapping(target = "updatedOn", ignore = true)
    @Mapping(target = "status", ignore = true)
    User toEntity(AddUserRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(UpdateProductRequest request, @MappingTarget User product);
}
