package com.emir.criptoapi.mapper;

import com.emir.criptoapi.dto.request.UserRequest;
import com.emir.criptoapi.dto.response.UserResponse;
import com.emir.criptoapi.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequest request);
    UserResponse toResponse(User user);
    List<UserResponse> toAllResponse(List<User> users);
}
