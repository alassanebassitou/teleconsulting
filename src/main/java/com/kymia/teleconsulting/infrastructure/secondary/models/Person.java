package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.base.Strings;
import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import com.kymia.teleconsulting.domain.enums.Gender;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "person")
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@AllArgsConstructor
@NoArgsConstructor
public abstract class Person extends Auditable<Person> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserType type;

    @Column(name = "last_name", nullable = false)
    private String lastname;

    @Column(name = "first_name", nullable = false)
    private String firstname;

    @Column
    private String phone;

    @Column
    private String picture;

    @Column(name = "validation_pin")
    private String validationPin;

    @Column
    @Enumerated(EnumType.STRING)
    private Gender gender;

    public static PersonDto toDomain(Person person) {
        PersonDto dto = new PersonDto();
        dto.setLastname(person.getLastname());
        dto.setFirstname(person.getFirstname());
        dto.setEmail(person.getEmail());
        dto.setPassword(person.getPassword());
        dto.setUserType(person.getType());

        if (!Strings.isNullOrEmpty(person.getPhone())){
            dto.setPhone(person.getPhone());
        }

        if (!Strings.isNullOrEmpty(person.getPicture())){
            dto.setPhone(person.getPicture());
        }
        return dto;
    }

}
