package com.kymia.teleconsulting.infrastructure.secondary.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@DiscriminatorValue(value = "ADMIN")
public class Admin extends Person{
}
