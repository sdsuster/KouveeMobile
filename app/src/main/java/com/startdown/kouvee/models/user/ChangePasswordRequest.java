package com.startdown.kouvee.models.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ChangePasswordRequest {
    private String currentPass;
    private String confirmPass;
    private String newPass;
}
