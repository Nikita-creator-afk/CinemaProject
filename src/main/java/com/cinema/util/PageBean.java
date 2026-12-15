package com.cinema.util;

import java.util.List;

public class PageBean<T> {
    private final List<T> list;
    private final int currentPage;
    private final int pageSize;
    private final int totalCount;
    private final int totalPages;

    public PageBean(List<T> list, int currentPage, int pageSize, int totalCount) {
        this.list = list;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.totalCount = totalCount;
        this.totalPages = (int) Math.ceil((double) totalCount / pageSize);
    }

    public List<T> getList() { return list; }
    public int getCurrentPage() { return currentPage; }
    public int getPageSize() { return pageSize; }
    public int getTotalCount() { return totalCount; }
    public int getTotalPages() { return totalPages; }

    public boolean isHasPrev() { return currentPage > 1; }
    public boolean isHasNext() { return currentPage < totalPages; }
}