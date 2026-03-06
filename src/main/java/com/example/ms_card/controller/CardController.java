package com.example.ms_card.controller;

import com.example.ms_card.dto.CardCreateRequest;
import com.example.ms_card.dto.CardResponse;
import com.example.ms_card.dto.CardUpdateRequest;
import com.example.ms_card.entity.Card;
import com.example.ms_card.mapper.CardMapper;
import com.example.ms_card.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService service;
    private final CardMapper mapper;

    @PostMapping
    public ResponseEntity<CardResponse> create(
            @Valid @RequestBody CardCreateRequest request) {

        CardResponse response =
                mapper.toResponse(service.create(mapper.toEntity(request)));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{number}")
    public ResponseEntity<CardResponse> get(@PathVariable String number) {

        CardResponse response =
                mapper.toResponse(service.get(number));

        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<CardResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CardUpdateRequest request) {

        CardResponse response =
                mapper.toResponse(service.update(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<Page<CardResponse>> getActiveCards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<CardResponse> response =
                service.getActiveCards(PageRequest.of(page, size))
                        .map(mapper::toResponse);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{number}/deduct")
    public ResponseEntity<CardResponse> deductBalance(
            @PathVariable String number,
            @RequestParam BigDecimal amount) {

        CardResponse response =
                mapper.toResponse(service.deductBalance(number, amount));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{number}/balance")
    public ResponseEntity<BigDecimal> getBalance(@PathVariable String number) {

        Card card = service.get(number);

        return ResponseEntity.ok(card.getBalance());
    }
}
