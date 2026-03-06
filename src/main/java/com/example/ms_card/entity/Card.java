package com.example.ms_card.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE cards SET deleted = true, status='DELETED' WHERE id=?")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    private String holderName;

    private String expiryDate;

    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private CardStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
