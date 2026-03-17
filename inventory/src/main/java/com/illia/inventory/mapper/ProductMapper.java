package com.illia.inventory.mapper;


import com.illia.inventory.model.ProductDTO;
import com.illia.inventory.model.entity.Product;
import com.illia.inventory.model.request.AddProductRequest;
import com.illia.inventory.model.request.UpdateProductRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toDto(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "addedOn", ignore = true)
    @Mapping(target = "updatedOn", ignore = true)
    @Mapping(target = "status", ignore = true)
    Product toEntity(AddProductRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(UpdateProductRequest request, @MappingTarget Product product);
}
