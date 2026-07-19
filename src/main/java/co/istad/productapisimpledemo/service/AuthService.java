package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.auth.RegisterRequest;
import co.istad.productapisimpledemo.dto.auth.RegisterResponse;
import co.istad.productapisimpledemo.dto.user.UserResponse;
import co.istad.productapisimpledemo.dto.user.UserUpdateRequest;

public interface AuthService {

    // register the new user
    RegisterResponse register(RegisterRequest request );
    UserResponse updateUser (String keyCloakID, UserUpdateRequest request);


    void forgotPassword(String email);
}
