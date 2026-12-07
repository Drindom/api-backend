package com.drindom.api.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.drindom.api.common.PageVO;
import com.drindom.api.model.dto.InterfaceInfoCreateDTO;
import com.drindom.api.model.dto.InterfaceInfoQueryDTO;
import com.drindom.api.model.dto.InterfaceInfoUpdateDTO;
import com.drindom.api.model.dto.PageDTO;
import com.drindom.api.model.entity.InterfaceInfo;
import com.drindom.api.model.vo.InterfaceInfoDetailVO;
import com.drindom.api.model.vo.InterfaceInfoListVO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

public interface InterfaceInfoService extends IService<InterfaceInfo> {

    PageVO<InterfaceInfoListVO> page(PageDTO pageDTO, InterfaceInfoQueryDTO queryDTO);

    void create(Long userId, InterfaceInfoCreateDTO request);

    InterfaceInfoDetailVO detail(Long id);

    void update(Long userId, Long id, InterfaceInfoUpdateDTO updateDTO);

    void publish(Long userId, Long id);

    void unpublish(Long userId, Long id);

    void delete(Long userId, Long id);

}
