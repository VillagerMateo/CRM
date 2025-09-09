package com.git.villagermateo.crmservice.service;

import com.git.villagermateo.crmservice.model.Company;

import java.util.List;

public interface CompanyService {
    List<Company> findAll();
    Company findById(Long id);
    Company create(Company c);
    Company update(Long id, Company patch);
    void delete(Long id);
}
