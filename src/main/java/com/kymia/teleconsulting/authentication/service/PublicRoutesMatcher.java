package com.kymia.teleconsulting.authentication.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class PublicRoutesMatcher implements RequestMatcher {

    protected static final String GET = "GET";
    protected static final String POST = "POST";
    protected static final String PUT = "PUT";
    protected static final String DELETE = "DELETE";

    private static final List<RequestMatcher> COMMON_MATCHERS = Stream.of(
            //"swagger",
                    "swagger-ui/",
                    "swagger-ui.html",
                    "swagger-ui-custom.html",
                    "v3/api-docs/",
                    "api-docs",
                    "swagger-resources/",
                    "webjars/",
                    "images/")
            .map(route -> "/" + route + "**")
            .map(pattern -> PathPatternRequestMatcher.withDefaults().matcher(pattern))
            .collect(toList());

    private final RequestMatcher delegate;

    public PublicRoutesMatcher(RequestMatcher... additionalMatchers) {
        List<RequestMatcher> matchers = new ArrayList<>(COMMON_MATCHERS);
        matchers.addAll(List.of(additionalMatchers));

        delegate = new OrRequestMatcher(matchers);
    }

    @Override
    public boolean matches(HttpServletRequest request) {
        return delegate.matches(request);
    }
}
