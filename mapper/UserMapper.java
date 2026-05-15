package user_management_mvc.mapper;

import user_management_mvc.model.User;
import user_management_mvc.model.dto.CreateUserDto;
import user_management_mvc.model.dto.UserResponseDto;

import java.util.Random;
import java.util.UUID;

public class UserMapper {
    public User fromUserCreateUserDtoToUser(CreateUserDto createUserDto){
        return new User(new Random().nextInt(9999999),
                UUID.randomUUID().toString(),
                createUserDto.name(), createUserDto.email(),
                createUserDto.password(), "https://imgs.search.brave.com/Lea-7r9QnLJqXYkRcjLakdxLhlwyqSPI5DW1Hnjv09c/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9jZG4u/dmVjdG9yc3RvY2su/Y29tL2kvNTAwcC8y/Ny81Mi9tYWxlLWF2/YXRhci1wcm9maWxl/LXBpY3R1cmUtaWNv/bi1pc29sYXRlZC1v/bi13aGl0ZS12ZWN0/b3ItMzI0NDI3NTIu/anBn"
        );
    }

    public UserResponseDto fromUserToUserResponseDto(User user){
        return new UserResponseDto(
                user.getUuid(),
                user.getName(),
                user.getEmail(),
                user.getProfile());
    }
}
