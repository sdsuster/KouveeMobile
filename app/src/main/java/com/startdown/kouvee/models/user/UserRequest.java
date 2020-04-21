package com.startdown.kouvee.models.user;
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
    private String name;

    private String username;

    private String password;

    private String email;

    private String telephone;

    private String address;

    private String birthDate;

}
