package com.git.villagermateo.crmservice.repository;


import com.git.villagermateo.crmservice.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
