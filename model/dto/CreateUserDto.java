package user_management_mvc.model.dto;

public record CreateUserDto(
        String name,
        String email,
        String password
) {
}
