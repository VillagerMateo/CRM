package com.git.villagermateo.crmservice.service;

import com.git.villagermateo.crmservice.exception.NotFoundException;
import com.git.villagermateo.crmservice.model.Company;
import com.git.villagermateo.crmservice.repository.CompanyRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository repository;

    public CompanyServiceImpl(CompanyRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    public List<Company> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Company findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Company not found!"));
    }

    @Override
    public Company create(Company c) {
        return repository.save(c);
    }

    @Override
    public Company update(Long id, Company patch) {
        Company e = findById(id);
        e.setName(patch.getName());
        e.setEmail(patch.getEmail());
        e.setPhone(patch.getPhone());
        return repository.save(e);
    }

    @Override
    public void delete(Long id) {
        if(!repository.existsById(id)) throw new NotFoundException("No company found to remove!");
        repository.deleteById(id);
    }
}
