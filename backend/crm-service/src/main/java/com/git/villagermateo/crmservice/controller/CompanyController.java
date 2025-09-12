package com.git.villagermateo.crmservice.controller;

import com.git.villagermateo.crmservice.dto.CompanyCreateRequest;
import com.git.villagermateo.crmservice.dto.CompanyDto;
import com.git.villagermateo.crmservice.mapper.CompanyMapper;
import com.git.villagermateo.crmservice.model.Company;
import com.git.villagermateo.crmservice.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public CompanyDto create(@Valid @RequestBody CompanyCreateRequest req) {
        return mapper.toDto(service.create(mapper.fromCreate(req)));
    }

    @PutMapping("/{id}")
    public CompanyDto update(@PathVariable Long id, @Valid @RequestBody CompanyCreateRequest req) {
        Company existing = service.findById(id);
        mapper.apply(req, existing);
        return mapper.toDto(service.update(id, existing));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
