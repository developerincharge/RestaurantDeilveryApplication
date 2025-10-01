package com.rizvi.decode.userservice.mapper;

import com.rizvi.decode.userservice.dto.UserDTO;
import com.rizvi.decode.userservice.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface UserMapper {


    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User mapUserDTOToUser(UserDTO userDTO);
    UserDTO mapUserToUserDTO(User user);

}