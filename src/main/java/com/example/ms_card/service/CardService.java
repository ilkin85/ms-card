package com.example.ms_card.service;

import com.example.ms_card.dto.CardUpdateRequest;
import com.example.ms_card.entity.Card;
import com.example.ms_card.entity.CardStatus;
import com.example.ms_card.exception.CardAlreadyExistsException;
import com.example.ms_card.exception.CardNotFoundException;
import com.example.ms_card.mapper.CardMapper;
import com.example.ms_card.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository repo;
    private final CardMapper mapper;

    @Transactional
    public Card create(Card card) {
        repo.findByCardNumber(card.getCardNumber())
                .ifPresent(c -> {
                    throw new CardAlreadyExistsException("Card already exists");
                });

        // Default olaraq status ACTIVE veririk
        if (card.getStatus() == null) {
            card.setStatus(CardStatus.ACTIVE);
        }

        return repo.save(card);
    }

    @Transactional(readOnly = true)
    public Card get(String number) {
        return repo.findByCardNumber(number)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));
    }
    @Transactional
    public Card update(Long id, CardUpdateRequest request) {

        Card card = repo.findById(id)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));

        mapper.updateCardFromDto(request, card);

        return repo.save(card);
    }

    @Transactional
    public void delete(Long id) {
        Card card = repo.findById(id)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));

        card.setStatus(CardStatus.DELETED); // soft delete
        repo.save(card);
    }

    @Transactional(readOnly = true)
    public Page<Card> getActiveCards(Pageable pageable) {
        return repo.findAllByStatus(CardStatus.ACTIVE, pageable);
    }
    @Transactional
    public Card deductBalance(String cardNumber, BigDecimal amount) {

        Card card = repo.findByCardNumber(cardNumber)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));

        if (card.getStatus() != CardStatus.ACTIVE) {
            throw new IllegalStateException("Card is not active");
        }

        if (card.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }

        card.setBalance(card.getBalance().subtract(amount));

        return repo.save(card);
    }
}