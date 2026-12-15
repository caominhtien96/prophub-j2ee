package com.prophub.dto;

import com.prophub.entity.Property;
import com.prophub.enums.ListingType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PropertyFormRequest {

    @NotBlank(message = "Vui lòng nhập tiêu đề tin đăng")
    @Size(min = 10, max = 250, message = "Tiêu đề phải từ 10 đến 250 ký tự")
    private String title;

    @NotBlank(message = "Vui lòng nhập mô tả chi tiết")
    @Size(min = 20, max = 5000, message = "Mô tả phải từ 20 đến 5000 ký tự")
    private String description;

    @NotNull(message = "Vui lòng nhập mức giá")
    @DecimalMin(value = "100000", message = "Mức giá phải từ 100.000 VNĐ trở lên")
    private BigDecimal price;

    @NotNull(message = "Vui lòng nhập diện tích")
    @DecimalMin(value = "5.0", message = "Diện tích phải từ 5 m² trở lên")
    @DecimalMax(value = "1000000.0", message = "Diện tích không hợp lệ")
    private Double area;

    @Min(value = 0, message = "Số phòng ngủ không được âm")
    @Max(value = 50, message = "Số phòng ngủ không hợp lệ")
    private Integer bedrooms = 0;

    @Min(value = 0, message = "Số phòng tắm không được âm")
    @Max(value = 50, message = "Số phòng tắm không hợp lệ")
    private Integer bathrooms = 0;

    @NotBlank(message = "Vui lòng nhập địa chỉ cụ thể")
    @Size(max = 255, message = "Địa chỉ không quá 255 ký tự")
    private String address;

    @NotBlank(message = "Vui lòng nhập Tỉnh / Thành phố")
    @Size(max = 100)
    private String city;

    @NotBlank(message = "Vui lòng nhập Quận / Huyện")
    @Size(max = 100)
    private String district;

    @Size(max = 100)
    private String ward;

    private Double latitude;

    private Double longitude;

    @NotNull(message = "Vui lòng chọn hình thức giao dịch")
    private ListingType listingType = ListingType.SALE;

    @NotNull(message = "Vui lòng chọn danh mục bất động sản")
    private Long categoryId;

    @Size(max = 120, message = "Tình trạng pháp lý không quá 120 ký tự")
    private String legalStatus;

    public static PropertyFormRequest fromEntity(Property p) {
        PropertyFormRequest dto = new PropertyFormRequest();
        dto.setTitle(p.getTitle());
        dto.setDescription(p.getDescription());
        dto.setPrice(p.getPrice());
        dto.setArea(p.getArea());
        dto.setBedrooms(p.getBedrooms() != null ? p.getBedrooms() : 0);
        dto.setBathrooms(p.getBathrooms() != null ? p.getBathrooms() : 0);
        dto.setAddress(p.getAddress());
        dto.setCity(p.getCity());
        dto.setDistrict(p.getDistrict());
        dto.setWard(p.getWard());
        dto.setLatitude(p.getLatitude());
        dto.setLongitude(p.getLongitude());
        dto.setListingType(p.getListingType());
        dto.setCategoryId(p.getCategory() != null ? p.getCategory().getId() : null);
        dto.setLegalStatus(p.getLegalStatus());
        return dto;
    }
}
