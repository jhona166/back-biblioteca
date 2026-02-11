package org.example.dto;

import java.util.List;

public class HistoryPageDto {

    private List<HistoryItemDto> items;
    private Long total;
    private Integer page;
    private Integer size;

    public HistoryPageDto() {}

    public HistoryPageDto(List<HistoryItemDto> items, Long total, Integer page, Integer size) {
        this.items = items;
        this.total = total;
        this.page = page;
        this.size = size;
    }

    public List<HistoryItemDto> getItems() { return items; }
    public void setItems(List<HistoryItemDto> items) { this.items = items; }

    public Long getTotal() { return total; }
    public void setTotal(Long total) { this.total = total; }

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }

    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }
}
