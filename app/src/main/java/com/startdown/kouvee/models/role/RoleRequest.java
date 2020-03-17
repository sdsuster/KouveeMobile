package com.startdown.kouvee.models.role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleRequest  {
    private String name;

    private boolean cashier;

    private boolean customer;

    private boolean customerService;

    private boolean owner;


}
