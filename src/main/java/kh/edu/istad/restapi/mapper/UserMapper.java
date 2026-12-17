package kh.edu.istad.restapi.mapper;


import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "isActive", expression = "java(savedUser.getInactive() != null ? String.valueOf(!savedUser.getInactive()) : null)")
    UserResponse userToUserResponse(User savedUser);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}
