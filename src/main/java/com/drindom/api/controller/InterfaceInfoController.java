package com.drindom.api.controller;

import com.drindom.api.common.ApiResult;
import com.drindom.api.common.PageVO;
import com.drindom.api.model.dto.InterfaceInfoCreateDTO;
import com.drindom.api.model.dto.InterfaceInfoQueryDTO;
import com.drindom.api.model.dto.InterfaceInfoUpdateDTO;
import com.drindom.api.model.dto.PageDTO;
import com.drindom.api.model.vo.InterfaceInfoDetailVO;
import com.drindom.api.model.vo.InterfaceInfoListVO;
import com.drindom.api.service.InterfaceInfoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/interface")
@RequiredArgsConstructor
public class InterfaceInfoController {

    private final InterfaceInfoService interfaceInfoService;

    @GetMapping
    public ApiResult<PageVO<InterfaceInfoListVO>> list(
            @Valid PageDTO pageDTO, InterfaceInfoQueryDTO queryDTO) {
        PageVO<InterfaceInfoListVO> pageVO = interfaceInfoService.page(pageDTO, queryDTO);
        return ApiResult.ok(pageVO);
    }

    @GetMapping("/detail/{id}")
    public ApiResult<InterfaceInfoDetailVO> detail(
            @PathVariable @Positive(message = "接口 id 必须为正数") Long id) {
        InterfaceInfoDetailVO vo = interfaceInfoService.detail(id);
        return ApiResult.ok(vo);
    }

    @PostMapping
    public ApiResult<Void> create(
            @RequestHeader("X-User-Id") Long userId,
            @RequestBody @Valid InterfaceInfoCreateDTO createDTO) {
        interfaceInfoService.create(userId, createDTO);
        return ApiResult.ok();
    }

    @PutMapping("/{id}")
    public ApiResult<Void> update(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable @Positive(message = "接口 id 必须为正数") Long id,
            @RequestBody @Valid InterfaceInfoUpdateDTO updateDTO) {
        interfaceInfoService.update(userId, id, updateDTO);
        return ApiResult.ok();
    }

    @PutMapping("/{id}/publish")
    public ApiResult<Void> publish(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable @Positive(message = "接口 id 必须为正数") Long id) {
        interfaceInfoService.publish(userId, id);
        return ApiResult.ok();
    }

    @PutMapping("/{id}/unpublish")
    public ApiResult<Void> unpublish(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable @Positive(message = "接口 id 必须为正数") Long id) {
        interfaceInfoService.unpublish(userId, id);
        return ApiResult.ok();
    }

    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable @Positive(message = "接口 id 必须为正数") Long id) {
        interfaceInfoService.delete(userId, id);
        return ApiResult.ok();
    }

}
