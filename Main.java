package user_management_mvc;

import user_management_mvc.view.UserUI;

import java.util.UUID;

public class Main {

    public static void main(String[] args) {
        UserUI.getRendered();




//        UserController userController = new UserController();
//        // 1. Create a User
//        userController.createUser(new CreateUserDto("Jame", "jame@gmail.com", "password123"));
//        userController.createUser(new CreateUserDto("Jane", "jane@gmail.com", "securePass"));
//
//        // 2. Test Search (The fix we made earlier)
////        System.out.println("--- Searching for 'Ja' ---");
////        var searchResults = userController.searchUserByName("Ja");
////        System.out.println(searchResults);
//
//        // 3. Get All Users
//        System.out.println("--- All Users ---");
//        System.out.println(userController.gelALlUsers());
//        APIResponseTemplate<CreateUserDto> userDtoAPIResponseTemplate =  userController.createUser(
//                new CreateUserDto(
//                        "jame",
//                        "jame@gmail.com",
//                        "@#@!!#"
//                )
//        );
//
//        System.out.println(userDtoAPIResponseTemplate);
    }
}
