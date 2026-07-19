package co.istad.productapisimpledemo.dto.user;


import lombok.Builder;

@Builder
public record UserUpdateRequest(
        String firstName,
        String lastName,
        String gender,
        String email,
        String biography,
        String profileUrl
){}
