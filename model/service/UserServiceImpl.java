package user_management_mvc.model.service;

import user_management_mvc.mapper.UserMapper;
import user_management_mvc.model.User;
import user_management_mvc.model.UserDao;
import user_management_mvc.model.UserDatabase;
import user_management_mvc.model.dto.CreateUserDto;
import user_management_mvc.model.dto.UpdateRequestDto;
import user_management_mvc.model.dto.UserResponseDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class UserServiceImpl implements UserService{
    private  final UserDao userDao = new UserDao();
    private final UserMapper userMapper = new UserMapper();

    @Override
    public UserResponseDto createUser(CreateUserDto createUserDto) {
        // create user
        // map from CreateUserDto to User
        // create object from user

        User user = userMapper.fromUserCreateUserDtoToUser(createUserDto);
        userDao.save(user);
        // map from User to UserResponseDto
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
//        List<User> users = userDao.findAll();
//        List<UserResponseDto> userResponseDtos = new ArrayList<>();
//        for (User user : users){
//            UserResponseDto userResponseDto = new UserResponseDto(
//                    user.getUuid(), user.getName(),
//                    user.getEmail(), user.getProfile()
//            );
//            userResponseDtos.add(userResponseDto);
//        }
//        return userResponseDtos;
//        return userDao.findAll().stream()
//                .map(u-> new UserResponseDto(u.getUuid(),
//                        u.getName(),
//                        u.getEmail(),
//                        u.getProfile()))
//                .toList();

        return userDao.findAll().stream()
                .map(userMapper::fromUserToUserResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        User user = userDao.findAll().stream()
                .filter(u-> u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User with UUID " + uuid + " does not exist!"));
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {
        User user = userDao.findAll().stream()
                .filter(u -> u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User with UUID " + uuid + " does not exist!"));
        if (updateRequestDto.name() != null && !updateRequestDto.name().isBlank()) {
            user.setName(updateRequestDto.name());
        }
        if (updateRequestDto.email() != null && !updateRequestDto.email().isBlank()) {
            user.setEmail(updateRequestDto.email());
        }
        if (updateRequestDto.password() != null && !updateRequestDto.password().isBlank()) {
            user.setPassword(updateRequestDto.password());
        }
        if (updateRequestDto.profile() != null && !updateRequestDto.profile().isBlank()) {
            user.setProfile(updateRequestDto.profile());
        }

        userDao.update(user);
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public int deleteUserByUuid(String uuid) {
        User user = userDao.findAll().stream()
                .filter(u-> u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "User with : " + uuid + " has not been found!"
                ));
        userDao.remove(user);
        return 1;
    }

    @Override
    public List<UserResponseDto> searchUserByName(String name){
//        List<UserResponseDto> user = userDao.findAll().stream()
//                .filter(n -> n.getName().toLowerCase().contains(name.toLowerCase()))
//                .map(userMapper::fromUserToUserResponseDto)
//                .findFirst()
//                .orElseThrow(() -> new RuntimeException(
//                        "Book with : " + name + " has not been found!"
//                ));
//        return user;

        return userDao.findAll().stream()
                .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
                .map(userMapper::fromUserToUserResponseDto)
                .toList();
    }
}
