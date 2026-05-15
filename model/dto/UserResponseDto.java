package user_management_mvc.model.dto;

public record UserResponseDto (
        String uuid,
        String name,
        String email,
        String profile
) {
}
