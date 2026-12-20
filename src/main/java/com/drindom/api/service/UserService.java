package com.drindom.api.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.drindom.api.model.dto.RegisterDTO;
import com.drindom.api.model.entity.User;

public interface UserService extends IService<User> {

    void register(RegisterDTO request);
}
