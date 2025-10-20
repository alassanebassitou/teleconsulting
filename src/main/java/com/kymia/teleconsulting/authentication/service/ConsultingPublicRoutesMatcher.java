package com.kymia.teleconsulting.authentication.service;

import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.stereotype.Component;

@Component
public class ConsultingPublicRoutesMatcher extends PublicRoutesMatcher{

    public ConsultingPublicRoutesMatcher() {
        super(
                PathPatternRequestMatcher.withDefaults().matcher("/users/login"),
                PathPatternRequestMatcher.withDefaults().matcher("/admins"),
                PathPatternRequestMatcher.withDefaults().matcher("/agent/register"),
                PathPatternRequestMatcher.withDefaults().matcher("/patient/register")
        );
    }
}
