package com.drindom.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.drindom.api.auth.CurrentUserProvider;
import com.drindom.api.common.ApiResult;
import com.drindom.api.common.PageVO;
import com.drindom.api.constant.InterfaceInfoStatus;
import com.drindom.api.convert.InterfaceInfoConvert;
import com.drindom.api.exception.BusinessException;
import com.drindom.api.mapper.InterfaceInfoMapper;
import com.drindom.api.model.dto.InterfaceInfoCreateDTO;
import com.drindom.api.model.dto.InterfaceInfoQueryDTO;
import com.drindom.api.model.dto.InterfaceInfoUpdateDTO;
import com.drindom.api.model.dto.PageDTO;
import com.drindom.api.model.entity.InterfaceInfo;
import com.drindom.api.model.vo.InterfaceInfoDetailVO;
import com.drindom.api.model.vo.InterfaceInfoListVO;
import com.drindom.api.service.InterfaceInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InterfaceInfoServiceImpl extends ServiceImpl<InterfaceInfoMapper, InterfaceInfo> implements InterfaceInfoService {
    private static final InterfaceInfoConvert CONVERT = InterfaceInfoConvert.INSTANCE;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public PageVO<InterfaceInfoListVO> page(PageDTO pageDTO, InterfaceInfoQueryDTO queryDTO) {
        Page<InterfaceInfo> page = pageDTO.asPage();
        getBaseMapper().selectPage(page, queryDTO.getQueryWrapper());
        return PageVO.of(page, CONVERT::toListVO);
    }

    @Override
    public InterfaceInfoDetailVO detail(Long id) {
        InterfaceInfo entity = getById(id);
        if (entity == null)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
        return CONVERT.toDetailVO(entity);
    }

    @Override
    public void create(InterfaceInfoCreateDTO createDTO) {
        InterfaceInfo entity = CONVERT.toEntity(currentUserProvider.currentUserId(), createDTO);
        save(entity);
    }

    @Override
    public void update(Long id, InterfaceInfoUpdateDTO updateDTO) {
        checkUpdatePermission(id);

        boolean result = updateById(CONVERT.toEntity(id, updateDTO));
        if (!result)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
    }

    @Override
    public void publish(Long id) {
        checkUpdatePermission(id);
        boolean result = lambdaUpdate()
                .eq(InterfaceInfo::getId, id)
                .set(InterfaceInfo::getStatus, InterfaceInfoStatus.PUBLISHED)
                .update();
        if (!result)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
    }

    @Override
    public void unpublish(Long id) {
        checkUpdatePermission(id);
        boolean result = lambdaUpdate()
                .eq(InterfaceInfo::getId, id)
                .set(InterfaceInfo::getStatus, InterfaceInfoStatus.UNPUBLISHED)
                .update();
        if (!result)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
    }

    @Override
    public void delete(Long id) {
        checkUpdatePermission(id);
        boolean result = removeById(id);
        if (!result)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
    }

    private void checkUpdatePermission(Long id) {
        Long currentUserId = currentUserProvider.currentUserId();
        InterfaceInfo entity = getById(id);
        if (entity == null)
            throw new BusinessException(ApiResult.HttpStatus.NOT_FOUND, "接口不存在");
        if (!entity.getOwnerId().equals(currentUserId))
            throw new BusinessException(ApiResult.HttpStatus.FORBIDDEN, "无权操作该接口");
    }

}
