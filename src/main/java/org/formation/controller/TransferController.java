package org.formation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.dto.TransferDto;
import org.formation.entity.Transaction;
import org.formation.service.TransferService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService service;

    @PostMapping
    ResponseEntity<Void> transfer(@RequestBody @Valid TransferDto dto) {
        service.transfer(dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    PagedModel<Transaction> transactions(@PageableDefault(sort = "date", direction = Sort.Direction.DESC) Pageable pageable) {
        return new PagedModel<>(service.transactions(pageable));
    }
}
