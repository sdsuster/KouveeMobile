package com.startdown.kouvee.models.user;

import android.content.Context;

import com.startdown.kouvee.models.animalia.Animalia;
import com.startdown.kouvee.models.role.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User extends Animalia {

    private String username;

    private String email;

    private String photoUrl;

    private Role role;

    private String address;

    private String telephone;

    private boolean verified;

    private Date deletedAt;

    private Date birthDate;

}
