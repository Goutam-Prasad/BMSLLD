package com.goutamprasad.bookmyshowllld.controllers;

import com.goutamprasad.bookmyshowllld.dtos.ResponseStatus;
import com.goutamprasad.bookmyshowllld.dtos.SignUpRequestDto;
import com.goutamprasad.bookmyshowllld.dtos.SignUpResponseDto;
import com.goutamprasad.bookmyshowllld.models.User;
import com.goutamprasad.bookmyshowllld.services.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public SignUpResponseDto signUp(SignUpRequestDto requestDto) {
        // TODO: Handle the exceptions
        User user = userService.signUp(requestDto.getName(), requestDto.getPassword(), requestDto.getEmail());

        SignUpResponseDto responseDto = new SignUpResponseDto();
        responseDto.setUserId(user.getId());
        responseDto.setResponseStatus(ResponseStatus.SUCCESS);

        return responseDto;
    }

    // Implement Login functionality
}
