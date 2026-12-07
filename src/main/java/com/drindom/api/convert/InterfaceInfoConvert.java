package com.drindom.api.convert;

import com.drindom.api.model.dto.InterfaceInfoCreateDTO;
import com.drindom.api.model.dto.InterfaceInfoUpdateDTO;
import com.drindom.api.model.entity.InterfaceInfo;
import com.drindom.api.model.vo.InterfaceInfoDetailVO;
import com.drindom.api.model.vo.InterfaceInfoListVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InterfaceInfoConvert {
    InterfaceInfoConvert INSTANCE = Mappers.getMapper(InterfaceInfoConvert.class);

    @Mapping(target = "ownerId", source = "userId")
    @Mapping(target = "name", source = "create.name")
    @Mapping(target = "description", source = "create.description")
    @Mapping(target = "method", source = "create.method")
    @Mapping(target = "url", source = "create.url")
    @Mapping(target = "requestParams", source = "create.requestParams")
    @Mapping(target = "responseParams", source = "create.responseParams")
    @Mapping(target = "requestExample", source = "create.requestExample")
    @Mapping(target = "responseExample", source = "create.responseExample")
    InterfaceInfo toEntity(Long userId, InterfaceInfoCreateDTO create);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "update.name")
    @Mapping(target = "description", source = "update.description")
    @Mapping(target = "method", source = "update.method")
    @Mapping(target = "url", source = "update.url")
    @Mapping(target = "requestParams", source = "update.requestParams")
    @Mapping(target = "responseParams", source = "update.responseParams")
    @Mapping(target = "requestExample", source = "update.requestExample")
    @Mapping(target = "responseExample", source = "update.responseExample")
    InterfaceInfo toEntity(Long id, InterfaceInfoUpdateDTO update);

    InterfaceInfoListVO toListVO(InterfaceInfo entity);

    InterfaceInfoDetailVO toDetailVO(InterfaceInfo entity);
}
