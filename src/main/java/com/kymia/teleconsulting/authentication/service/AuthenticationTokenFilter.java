package com.kymia.teleconsulting.authentication.service;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static jakarta.servlet.http.HttpServletResponse.SC_UNAUTHORIZED;
import static org.apache.commons.lang3.StringUtils.isNotEmpty;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthenticationTokenFilter implements Filter {

    private final PublicRoutesMatcher publicRoutesMatcher;
    private final JwtService tokenService;
    private static final String TOKEN_PREFIX = "Bearer ";

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response =(HttpServletResponse) servletResponse;
        String authToken = tokenService.getToken(request);

        /*if (publicRoutesMatcher.matches(request)) {
            filterChain.doFilter(request, response);
            return;
        }*/

        if (isNotEmpty(authToken) && authToken.startsWith(TOKEN_PREFIX)) {
            log.info("token is not empty: ", authToken);
            try {
                SecurityContextHolder.getContext().setAuthentication(tokenService.getAuthentication(tokenService.parse(authToken)));
            } catch (ExpiredJwtException expiredException) {
                if (!publicRoutesMatcher.matches(request)) {
                    log.error("routers mistaken");
                    ((HttpServletResponse) servletResponse).setStatus(SC_UNAUTHORIZED);
                    return;
                }
            } catch (MalformedJwtException | UnsupportedJwtException | SignatureException exception) {
                log.error("JWT validation failed", exception);
                HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
                httpServletResponse.setStatus(SC_UNAUTHORIZED);
                httpServletResponse.getWriter().print("Exception: " + exception.getMessage());
                log.error("servlet response mistaken");
                return;
            }
        }
        log.info("Request url: {}", ((HttpServletRequest) servletRequest).getRequestURI());
        filterChain.doFilter(request, servletResponse);
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
