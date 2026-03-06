package com.example.ms_card.repository;

import com.example.ms_card.entity.Card;
import com.example.ms_card.entity.CardStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByCardNumber(String number);

    Page<Card> findAllByStatus(CardStatus status, Pageable pageable);

    @Query("SELECT c FROM Card c WHERE c.status = 'ACTIVE'")
    List<Card> findActiveCards();


}
