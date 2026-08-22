package com.example.ecommerceapi.mapper;

import com.example.ecommerceapi.dto.request.UserCreationRequest;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);
}
