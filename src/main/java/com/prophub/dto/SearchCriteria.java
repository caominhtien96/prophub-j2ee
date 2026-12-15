package com.prophub.dto;

import com.prophub.enums.ListingType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SearchCriteria {
    private String keyword;
    private ListingType listingType;
    private Long categoryId;
    private String city;
    private String district;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Double minArea;
    private Double maxArea;
    private Integer minBedrooms;
    private String sort = "newest";
}
