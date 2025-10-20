package com.kymia.teleconsulting.authentication.service;

import com.kymia.teleconsulting.domain.aggregate.security.ConsultingJwtAuthentication;
import com.kymia.teleconsulting.domain.aggregate.security.ParsedToken;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static com.kymia.teleconsulting.shared.utils.LambdaUtils.by;
import static java.lang.Math.toIntExact;
import static java.time.Instant.now;
import static java.time.temporal.ChronoUnit.MINUTES;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Date.from;
import static java.util.regex.Pattern.compile;

@Component
@Slf4j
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
    private String SECRET;

    @Value("${application.api.jwt-duration}")
    private Long durationToken;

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
        tokenExtractor = compile("(?:" + prefix + ")?\\s*(\\S+)\\s*$");

    }

    public String refresh(ParsedToken parsedToken, UserDetails user) {
        if (!Objects.equals(parsedToken.getUsername(), user.getUsername())) {
            throw new InsufficientAuthenticationException(INSUFFICIENT_AUTHENTICATION_EXCEPTION_MESSAGE);
        }

        return generateTokenFromClaims(parsedToken.getClaims());
    }

    private Key getSecretKey(){
        byte[] keyByte = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyByte);
    }

    public ParsedToken parse(String token) {
        return new ParsedToken(token, getSecretKey(), getConversionService());
    }

    public String getToken(@NotNull HttpServletRequest request) {
        return Optional.ofNullable(request.getHeader(header))
                .map(tokenExtractor::matcher)
                .filter(Matcher::matches)
                .map(matcher -> matcher.group(1))
                .orElseGet(() -> getToken(request.getCookies()));
    }

    public void addTokenToResponse(HttpServletResponse response, String token) {
        response.addCookie(getCookie(token));
        response.addHeader(header, prefix + ' ' + token);
    }

    private Cookie getCookie(String token) {
        return getCookie(token, toIntExact(Duration.ofMinutes(durationToken).get(SECONDS)));
    }

    public String generateTokenFromClaims(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(new HashMap<>(claims))
                .setExpiration(getExpirationDate())
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Date getExpirationDate() {
        return from(now().plus(durationToken, MINUTES));
    }

    public Authentication getAuthentication(ParsedToken token) {
        return new ConsultingJwtAuthentication(token);
    }

}
