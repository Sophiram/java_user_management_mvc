package user_management_mvc.model;

import java.util.List;

public class UserDao {
    public List<User> findAll(){
        return UserDatabase.users;
    }

    public int remove(User user){
        UserDatabase.users.remove(user);
        return 1;
    }

    public User update(User updatedUserData) {
        // 1. Find the existing user in the list
        User existingUser = UserDatabase.users.stream()
                .filter(u -> u.getUuid().equals(updatedUserData.getUuid()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User with UUID " + updatedUserData.getUuid() + " not found"));

        // 2. Update the fields of the existing object
        existingUser.setName(updatedUserData.getName());
        existingUser.setEmail(updatedUserData.getEmail());
        existingUser.setPassword(updatedUserData.getPassword());
        existingUser.setProfile(updatedUserData.getProfile());

        // 3. Just return the updated object. No .add() needed!
        return existingUser;
    }
//    public User update(User uuid){
//        User user = UserDatabase.users.stream()
//                .filter(u -> u.getUuid().equals(uuid.getUuid()))
//                .findFirst().get();
//        if (user == null || !user.equals(uuid.getUuid())){
//            throw new RuntimeException("User is not found");
//        }
//        user.setName(uuid.getName());
//        user.setEmail(uuid.getEmail());
//        user.setPassword(uuid.getPassword());
//        user.setProfile(uuid.getProfile());
//        UserDatabase.users.add(user);
//        return user;
//    }
    public User save(User user){
        UserDatabase.users.add(user);
        return user;
    }
}
