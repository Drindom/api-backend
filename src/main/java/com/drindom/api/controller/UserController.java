package com.drindom.api.controller;

import com.drindom.api.common.ApiResult;
import com.drindom.api.model.dto.RegisterDTO;
import com.drindom.api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ApiResult<Void> register(@Valid @RequestBody RegisterDTO request) {
        userService.register(request);
        return ApiResult.ok();
    }

}
