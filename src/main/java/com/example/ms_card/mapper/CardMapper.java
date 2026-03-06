package com.example.ms_card.mapper;

import com.example.ms_card.dto.CardCreateRequest;
import com.example.ms_card.dto.CardResponse;
import com.example.ms_card.dto.CardUpdateRequest;
import com.example.ms_card.entity.Card;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CardMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "createdAt", ignore = true)
    Card toEntity(CardCreateRequest dto);

    CardResponse toResponse(Card card);

    void updateCardFromDto(CardUpdateRequest request, @MappingTarget Card card);
}
