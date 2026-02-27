package org.example.dto;

import java.util.List;

public class RecommendationResponseDto {

    private List<RecommendationItemDto> items;

    public RecommendationResponseDto() {}

    public RecommendationResponseDto(List<RecommendationItemDto> items) {
        this.items = items;
    }

    public List<RecommendationItemDto> getItems() { return items; }
    public void setItems(List<RecommendationItemDto> items) { this.items = items; }
}
