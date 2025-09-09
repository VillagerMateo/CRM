package com.git.villagermateo.crmservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CompanyCreateRequest {
    @NotBlank
    public String name;
    @Email
    public String email;
    public String phone;
}
