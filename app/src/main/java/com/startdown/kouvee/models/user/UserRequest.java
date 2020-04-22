package com.startdown.kouvee.models.user;
import com.startdown.kouvee.models.animalia.AnimaliaRequest;
import com.startdown.kouvee.models.base.BaseRequest;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    private String username;

    private String password;

    private String email;

    private String telephone;

    private String address;
    private String name;
    private String birthDate;

}
