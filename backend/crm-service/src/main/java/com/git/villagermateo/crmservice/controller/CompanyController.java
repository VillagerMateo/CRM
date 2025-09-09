package com.git.villagermateo.crmservice.controller;

import com.git.villagermateo.crmservice.dto.CompanyDto;
import com.git.villagermateo.crmservice.mapper.CompanyMapper;
import com.git.villagermateo.crmservice.service.CompanyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    private final CompanyService service;
    private final CompanyMapper mapper;

    public CompanyController(CompanyService service, CompanyMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<CompanyDto> list() {
        return service.findAll().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public CompanyDto get(@PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }


}
