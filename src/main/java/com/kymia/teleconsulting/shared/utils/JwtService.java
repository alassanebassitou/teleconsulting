package com.kymia.teleconsulting.shared.utils;

import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.Cookie;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.Duration;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static io.jsonwebtoken.SignatureAlgorithm.HS256;
import static java.lang.Math.toIntExact;
import static java.time.Instant.now;
import static java.time.temporal.ChronoUnit.MINUTES;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Date.from;
import static java.util.regex.Pattern.compile;

@Service
public class JwtService {

    public static final String COOKIE_NAME = "token";
    protected static final String INSUFFICIENT_AUTHENTICATION_EXCEPTION_MESSAGE = "Le token ne peut pas être raffraîchi";
    @Getter
    private final ConversionService conversionService = new DefaultConversionService();

    @Value("${application.api.jwt-header}")
    private String header;

    @Value("${application.api.jwt-prefix}")
    private String prefix;

    @Getter
    @Value("${application.api.jwt-secret-key}")
    private String secretKey;

    private Pattern tokenExtractor;

    private static String getToken(Cookie[] cookies) {
        return cookies == null ? null : Stream.of(cookies)
                .filter(by(Cookie::getName, COOKIE_NAME))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }

    private static Cookie getCookie(String token, int maxAge) {
        Cookie cookie = new Cookie(COOKIE_NAME, token);
        cookie.setHttpOnly(true);
        cookie.setMaxAge(maxAge);
        cookie.setPath("/");
        return cookie;
    }

    public static void deleteCookie(HttpServletResponse response) {
        // Le seul moyen de supprimer un cookie est de le redéfinir avec une durée de vie égale à 0
        response.addCookie(getCookie(null, 0));
    }

    @PostConstruct
    public void init() {
        tokenExtractor = compile("(?:" + authPrefix + ")?\\s*(\\S+)\\s*$");
    }

    public String refresh(ParsedToken parsedToken, UserDetails user) {
        if (!Objects.equals(parsedToken.getUsername(), user.getUsername())) {
            throw new InsufficientAuthenticationException(INSUFFICIENT_AUTHENTICATION_EXCEPTION_MESSAGE);
        }

        return generateTokenFromClaims(parsedToken.getClaims());
    }

    public ParsedToken parse(String token) {
        return new ParsedToken(token, getSecret(), getConversionService());
    }

    public String getToken(HttpServletRequest request) {
        return Optional.ofNullable(request.getHeader(authHeader))
                .map(tokenExtractor::matcher)
                .filter(Matcher::matches)
                .map(matcher -> matcher.group(1))
                .orElseGet(() -> getToken(request.getCookies()));
    }

    public void addTokenToResponse(HttpServletResponse response, String token) {
        response.addCookie(getCookie(token));
        response.addHeader(authHeader, authPrefix + ' ' + token);
    }

    private Cookie getCookie(String token) {
        return getCookie(token, toIntExact(Duration.ofMinutes(expirationDuration).get(SECONDS)));
    }

    public String generateTokenFromClaims(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(new HashMap<>(claims))
                .setExpiration(getExpirationDate())
                .signWith(HS256, secret)
                .compact();
    }

    private Date getExpirationDate() {
        return from(now().plus(expirationDuration, MINUTES));
    }

    public Authentication getAuthentication(ParsedToken token) {
        return new ConsultingJwtAuthentication(token);
    }

}
