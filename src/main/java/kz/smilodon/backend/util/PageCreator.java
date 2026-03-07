package kz.smilodon.backend.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

public class PageCreator {

    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 25;

    public static PageRequest buildPageRequest(Integer page, Integer size) {
        final int queryPage;
        final int queryPageSize;

        if (page == null || page <= 0) queryPage = DEFAULT_PAGE;
        else queryPage = page - 1;

        if (size == null) queryPageSize = DEFAULT_PAGE_SIZE;
        else if (size > MAX_PAGE_SIZE) queryPageSize = MAX_PAGE_SIZE;
        else queryPageSize = size;

        Sort sort = Sort.by(Sort.Order.desc("publishedTimestamp")); // I'd make an Enum for that. E.g., BEER_NAME("beerName")

        return PageRequest.of(queryPage, queryPageSize, sort);
    }

}