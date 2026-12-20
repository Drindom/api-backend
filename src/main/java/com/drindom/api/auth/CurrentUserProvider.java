package com.drindom.api.auth;

import com.drindom.api.common.ApiResult;
import com.drindom.api.exception.BusinessException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserProvider {

    public Long currentUserId() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new BusinessException(ApiResult.HttpStatus.UNAUTHORIZED, "当前用户未登录");
        }
        return Long.valueOf(jwt.getSubject());
    }
}
