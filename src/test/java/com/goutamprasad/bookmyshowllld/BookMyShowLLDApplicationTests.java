package com.goutamprasad.bookmyshowllld;

import com.goutamprasad.bookmyshowllld.controllers.UserController;
import com.goutamprasad.bookmyshowllld.dtos.SignUpRequestDto;
import com.goutamprasad.bookmyshowllld.dtos.SignUpResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BookMyShowLLDApplicationTests {

    @Autowired
    private UserController userController;

    @Test
    void contextLoads() {
    }

    @Test
    public void testSignUpFunctionality() {
        SignUpRequestDto requestDto = new SignUpRequestDto();
        requestDto.setName("Eswar");
        requestDto.setPassword("123456");
        requestDto.setEmail("eshwar@gmail.com");

        SignUpResponseDto responseDto = userController.signUp(
                requestDto
        );

        System.out.println(responseDto.getUserId());
    }

}
