package com.kymia.teleconsulting.infrastructure.primary.resource.response;

import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminResponse {

    private String email;
    private String lastname;
    private String firstname;
    private String phone;
    private String picture;

}
