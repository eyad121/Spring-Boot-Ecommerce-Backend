package com.ecommerce.mapper;

import com.ecommerce.dto.UserCreateDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.dto.UserUpdateDTO;
import com.ecommerce.entity.User;
import org.mapstruct.*;
import org.springframework.stereotype.Component;

import java.util.List;


@Mapper(componentModel = "spring")
public interface UserMapper {
    // GET
    UserResponseDTO toResponseDTO(User user);

    //LIST MAPPING
    List<UserResponseDTO> toResponseDTOList(List<User> users);

    // POST
    @Mapping(target = "id", ignore = true)
    User toEntity(UserCreateDTO dto);

    // PUT
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(UserUpdateDTO dto, @MappingTarget User user);
}
