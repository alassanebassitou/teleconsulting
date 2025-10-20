package com.kymia.teleconsulting.domain.aggregate.security;

import com.kymia.teleconsulting.domain.enums.UserType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.Getter;
import lombok.Setter;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.TypeDescriptor;

import java.security.Key;
import java.time.ZonedDateTime;
import java.util.Set;

import static com.kymia.teleconsulting.shared.utils.DateUtils.toZonedDateTime;
import static java.time.Instant.now;

@Getter
@Setter
public class ParsedToken {

    public static final String FIRSTNAME = "firstname";
    public static final String LASTNAME = "lastname";
    public static final String PHONE = "phone";
    public static final String PHOTO = "photo";
    public static final String ROLE = "role";
    public static final String USER_ID = "userId";
    public static final String RENDEZVOUS_LIMIT_TIME = "rendezvousLimitTime";
    public static final String PAYMENT_LIMIT_TIME = "paymentLimitTime";
    public static final String CONFIRMATION_LIMIT_TIME = "confirmationLimitTime";
    public static final String COMPLETE_PROFILE = "completeProfile";
    @Getter
    private Claims claims;
    private String firstname;
    private String lastname;
    private String phone;
    private String photo;
    private UserType role;
    private String userId;
    private Integer rendezvousLimitTime;
    private Integer paymentLimitTime;
    private Integer confirmationLimitTime;
    private Boolean completeProfile;

    private ConversionService conversionService;

    public ParsedToken(Claims claims, ConversionService conversionService) {
        this.claims = claims;
        this.conversionService = conversionService;

        this.firstname = null;
        this.lastname = null;
        this.phone = null;
        this.photo = null;
        this.role = null;
        this.userId = null;
        this.rendezvousLimitTime = null;
        this.paymentLimitTime = null;
        this.confirmationLimitTime = null;
        this.completeProfile = null;
    }

    public ParsedToken(String token, Key key, ConversionService conversionService) {
        //this(Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody(), conversionService);
        this(
                Jwts.parserBuilder()      // ✅ modern parser
                        .setSigningKey(key)   // pass the Key object
                        .build()
                        .parseClaimsJws(token)
                        .getBody(),
                conversionService
        );
        this.firstname = get(FIRSTNAME, String.class);
        this.lastname = get(LASTNAME, String.class);
        this.phone = get(PHONE, String.class);
        this.photo = get(PHOTO, String.class);
        this.role = get(ROLE, UserType.class);
        this.userId = get(USER_ID, String.class);
        this.rendezvousLimitTime = get(RENDEZVOUS_LIMIT_TIME, Integer.class);
        this.paymentLimitTime = get(PAYMENT_LIMIT_TIME, Integer.class);
        this.confirmationLimitTime = get(CONFIRMATION_LIMIT_TIME, Integer.class);
        this.completeProfile = get(COMPLETE_PROFILE, Boolean.class);
    }

    public String getUsername() {
        return claims.getSubject();
    }

    public ZonedDateTime getExpirationDate() {
        return toZonedDateTime(claims.getExpiration());
    }

    public boolean hasExpired() {
        return claims.getExpiration().toInstant().isBefore(now());
    }

    public final <T> T get(String claim, Class<T> targetClass) {
        return conversionService.convert(claims.get(claim), targetClass);
    }

    public final <T> Set<T> getSet(String claim, Class<T> targetElementClass) {
        Object source = claims.get(claim);
        return (Set<T>) conversionService
                .convert(source,
                        TypeDescriptor.forObject(source),
                        TypeDescriptor.collection(Set.class,
                                TypeDescriptor.valueOf(targetElementClass)));
    }
}
