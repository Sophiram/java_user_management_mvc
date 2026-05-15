package user_management_mvc.controller;

import user_management_mvc.model.dto.CreateUserDto;
import user_management_mvc.model.dto.UpdateRequestDto;
import user_management_mvc.model.dto.UserResponseDto;
import user_management_mvc.model.service.UserService;
import user_management_mvc.model.service.UserServiceImpl;
import user_management_mvc.utils.APIResponseTemplate;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public class UserController {
    private final UserService userService = new UserServiceImpl();
    public APIResponseTemplate<UserResponseDto> createUser(CreateUserDto createUserDto){
        try {
            return APIResponseTemplate.<UserResponseDto>builder()
                    .status(200)
                    .message("[✅] Created User Successfully")
                    .data(userService.createUser(createUserDto))
                    .timeStamp(LocalDate.now())
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Create user is not success");
        }
    }
//    public APIResponseTemplate<UserResponseDto> createUser(CreateUserDto createUserDto){
//        return new APIResponseTemplate<>(
//                200,
//                "[✅] Create user successfully",
//                LocalDate.now(),
//                userService.createUser(createUserDto)
//        );
//    }


    public APIResponseTemplate<List<UserResponseDto>> getAllUsers(){
        try {
            return APIResponseTemplate.<List<UserResponseDto>>builder()
                    .status(200)
                    .message("[✅] Get user by UUID successfully")
                    .timeStamp(LocalDate.now())
                    .data(userService.getAllUsers())
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Find all users not found");
        }
    }
//    public APIResponseTemplate<List<UserResponseDto>> getAllUsers(){
//        return new APIResponseTemplate<>(
//                200,
//                "[✅] Get all user successfully",
//                LocalDate.now(),
//                userService.getAllUsers()
//        );
//    }


    public APIResponseTemplate<UserResponseDto> getUserByUuid(String uuid){
        return new APIResponseTemplate<>(
                200,
                "[✅] Get user by UUID successfully",
                LocalDate.now(),
                userService.getUserByUuid(uuid)
        );
    }

    public APIResponseTemplate<UserResponseDto> updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto){
        return new APIResponseTemplate<>(
                200,
                "[✅] Updated User Successfully",
                LocalDate.now(),
                userService.updateUserByUuid(uuid, updateRequestDto)
        );
    }

    public APIResponseTemplate<Integer> deleteUserByUuid(String uuid){
        return new APIResponseTemplate<>(
                200,
                "[✅] Deleted User Successfully",
                LocalDate.now(),
                userService.deleteUserByUuid(uuid)
        );
    }

    public APIResponseTemplate<List<UserResponseDto>> searchUserByName(String name){
            return new APIResponseTemplate<>(
                    200,
                    "[✅] Search user by name successfully",
                    LocalDate.now(),
                    userService.searchUserByName(name)
            );
    }
}
