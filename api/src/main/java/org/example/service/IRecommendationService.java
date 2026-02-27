package org.example.service;

import org.example.dto.RecommendationResponseDto;

public interface IRecommendationService {
    RecommendationResponseDto recomendar(Integer usuarioId, Integer n, Double epsilon);
}
