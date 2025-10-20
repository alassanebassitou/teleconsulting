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
    private String password;
    private String lastname;
    private String firstname;
    private String phone;
    private String picture;

    /*public static AdminResponse convertToResponse(AdminDto adminDto){
        AdminResponse response = new AdminResponse();
       response.setEmail(adminDto.getEmail());
       response.setLastname(adminDto.getLastname());
       response.setFirstname(adminDto.getFirstname());
       response.setPicture(adminDto.getPicture());
       response.setPhone(adminDto.getPhone());

       return response;
    }*/
}
