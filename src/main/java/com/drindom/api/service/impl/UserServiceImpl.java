package com.drindom.api.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.drindom.api.common.ApiResult;
import com.drindom.api.constant.UserStatus;
import com.drindom.api.convert.UserConvert;
import com.drindom.api.exception.BusinessException;
import com.drindom.api.mapper.UserMapper;
import com.drindom.api.model.dto.RegisterDTO;
import com.drindom.api.model.entity.User;
import com.drindom.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private static final UserConvert CONVERT = UserConvert.INSTANCE;
    private final PasswordEncoder passwordEncoder;
    @Override
    public void register(RegisterDTO request) {
        boolean exist = lambdaQuery()
                .eq(User::getUsername, request.getUsername())
                .exists();
        if (exist) {
            throw new BusinessException(ApiResult.HttpStatus.REGISTER_USERNAME_EXIST, "用户名已存在");
        }

        User user = User.builder()
                .name(request.getName())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .status(UserStatus.ENABLED)
                .build();

        boolean result = save(user);
        if (!result) {
            throw new BusinessException(ApiResult.HttpStatus.INTERNAL_ERROR, "注册失败");
        }
    }
}
