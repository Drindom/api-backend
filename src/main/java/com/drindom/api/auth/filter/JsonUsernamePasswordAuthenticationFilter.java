package com.drindom.api.auth.filter;

import com.drindom.api.model.dto.LoginDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.RequestMatcher;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;

public class JsonUsernamePasswordAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

    private final JsonMapper jsonMapper;

    public JsonUsernamePasswordAuthenticationFilter(JsonMapper jsonMapper) {
        super(loginMatcher());
        this.jsonMapper = jsonMapper;
    }

    private static RequestMatcher loginMatcher() {
        return request -> "POST".equalsIgnoreCase(request.getMethod())
                && "/login".equals(request.getRequestURI());
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException, ServletException {
        LoginDTO login;
        try {
            login = jsonMapper.readValue(request.getInputStream(), LoginDTO.class);
        } catch (Exception e) {
            throw new AuthenticationServiceException("登录请求体不是合法 JSON", e);
        }
        if (login == null
                || login.getUsername() == null || login.getUsername().isBlank()
                || login.getPassword() == null || login.getPassword().isBlank()) {
            throw new AuthenticationServiceException("用户名或密码不能为空");
        }

        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword());
        return getAuthenticationManager().authenticate(token);
    }

}
