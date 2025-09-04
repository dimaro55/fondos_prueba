package com.btg.fondos_prueba.web.controller;

import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.domain.service.LinkageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vinculaciones")
public class LinkageController {
    private final LinkageService linkageService;


    public LinkageController(LinkageService linkageService) {
        this.linkageService = linkageService;
    }

    @GetMapping
    public ResponseEntity<List<LinkageDto>> getAllLinkages() {
        return ResponseEntity.ok(linkageService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LinkageDto>> getLinkageById(@PathVariable String id) {
        return ResponseEntity.ok(linkageService.findById(id));
    }

    @PostMapping
    public ResponseEntity<LinkageDto> createLinkage(@RequestBody LinkageDto linkageDto) {
        LinkageDto createdLinkage = linkageService.save(linkageDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLinkage);
    }
    @PutMapping
    public ResponseEntity<LinkageDto> upDateLinkage(@RequestBody LinkageDto linkageDto) {
        LinkageDto upDateLinkage = linkageService.upDate(linkageDto);
        return ResponseEntity.status(HttpStatus.OK).body(upDateLinkage);
    }
}
