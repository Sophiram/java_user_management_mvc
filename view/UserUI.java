package user_management_mvc.view;

import user_management_mvc.TableView;
import user_management_mvc.controller.UserController;
import user_management_mvc.model.User;
import user_management_mvc.model.dto.CreateUserDto;
import user_management_mvc.model.dto.UpdateRequestDto;
import user_management_mvc.model.dto.UserResponseDto;
import user_management_mvc.utils.APIResponseTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserUI {
    private static final UserController userController = new UserController();
    private static final Scanner scanner = new Scanner(System.in);
    private static void thumbnail(){
        System.out.println("""
                ======================= User Management System =======================
                1. Create User
                2. Search User by UUID
                3. Search User by Name
                4. Delete User by UUID
                5. Update User by UUID
                6. List all Users
                7. Exit
                ======================= 🔎 ❌ ✅ 🧑‍🦰 🤦‍♂️ 💆‍♂️ 📁 =======================
                """);
    }

    private static int insertOption(){
        System.out.print("[👉] Insert your option : ");
        try {
            int option = Integer.parseInt(scanner.nextLine());
            return option;
        } catch (NumberFormatException e) {
            return -1; // Invalid option
        }
    }
    public static void getRendered(){
         while (true){
                thumbnail();
             try {
                 switch (insertOption()){
                     case 1-> {
                         System.out.println("--- Create User ---");
                         System.out.print("[👉🙍‍♂️✅] Insert Name: ");
                         String name = scanner.nextLine();

                         System.out.print("[👉✉️️✅] Insert Email: ");
                         String email = scanner.nextLine();

                         System.out.print("[👉🔑✅] Insert Password: ");
                         String password = scanner.nextLine();

                         CreateUserDto createUserDto = new CreateUserDto(name, email, password);
                         APIResponseTemplate<UserResponseDto> createUser = userController.createUser(createUserDto);
                         System.out.println(createUser);
 //                        TableView.displaySingle(createUser);
                     }
                     case 2->{
                         System.out.println("Search User by UUID");
                         System.out.print("[👉🙍‍♂️✅] Insert UUID to search: ");
                         String uuid = scanner.nextLine();

                         APIResponseTemplate<UserResponseDto> searchByUuid = userController.getUserByUuid(uuid);
                         System.out.println(searchByUuid);
                         TableView.displaySingle(searchByUuid);
                     }
                     case 3->{
                         System.out.println("Search User by Name");
                         System.out.print("[👉🙍‍♂️✅] Insert Name to search: ");
                         String name = scanner.nextLine();
                         var response = userController.searchUserByName(name);
                         System.out.println(response);
                         TableView.displayTable(response.data());
                     }
                     case 4->{
                         System.out.println("Delete User by UUID");
                         System.out.print("[👉🙍‍♂️✅] Insert UUID to delete: ");
                         String uuid = scanner.nextLine();
                         var response = userController.deleteUserByUuid(uuid);
                         System.out.println("✅ User uuid:" + uuid +   " deleted successfully.");
                     }
                     case 5->{
                         System.out.println("--- Update User ---");
                         System.out.print("[👉] Insert UUID to update: ");
                         String uuid = scanner.nextLine();

                         System.out.print("[👉] New Name: ");
                         String name = scanner.nextLine();

                         System.out.print("[👉] New Email: ");
                         String email = scanner.nextLine();

                         System.out.print("[👉] New Password: ");
                         String password = scanner.nextLine();

                         System.out.print("[👉] New Profile URL: ");
                         String profile = scanner.nextLine();

                         UpdateRequestDto requestDto = new UpdateRequestDto(name, email, password, profile);
                         APIResponseTemplate<UserResponseDto> update = userController.updateUserByUuid(uuid, requestDto);
                         System.out.println(update);
                         TableView.displaySingle(update);
                     }
                     case 6->{
                         System.out.println("=======================✅👉 List all Users 👈✅=======================");
                         System.out.println("======================= User Management System =======================\n");
                         TableView.displayTable(userController.getAllUsers().data());
                     }
                     case 7-> {
                         System.exit(0);
                     }
                     default -> System.out.println("No invalid option");
                 }
             } catch (Exception e) {
                 System.err.println("\n❌ ERROR: " + e.getMessage() + "\n");
             }
         }
    }
}
