package com.git.villagermateo.crmservice.mapper;

import com.git.villagermateo.crmservice.dto.CompanyCreateRequest;
import com.git.villagermateo.crmservice.dto.CompanyDto;
import com.git.villagermateo.crmservice.model.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {
    public CompanyDto toDto(Company e) {
        CompanyDto d = new CompanyDto();
        d.id = e.getId();
        d.email = e.getEmail();
        d.name = e.getName();
        d.phone = e.getPhone();
        return d;
    }

    public Company fromCreate(CompanyCreateRequest r) {
        Company e = new Company();
        e.setName(r.name);
        e.setEmail(r.email);
        e.setPhone(r.phone);
        return e;
    }

    public void apply(CompanyCreateRequest r, Company e) {
        e.setName(r.name);
        e.setEmail(r.email);
        e.setPhone(r.phone);
    }
}
