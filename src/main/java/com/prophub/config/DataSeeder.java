package com.prophub.config;

import com.prophub.entity.Category;
import com.prophub.entity.Property;
import com.prophub.entity.PropertyImage;
import com.prophub.entity.User;
import com.prophub.enums.ListingType;
import com.prophub.enums.PropertyStatus;
import com.prophub.enums.Role;
import com.prophub.repository.CategoryRepository;
import com.prophub.repository.PropertyRepository;
import com.prophub.repository.UserRepository;
import com.prophub.util.FormatUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PropertyRepository propertyRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.enabled:true}")
    private boolean seedEnabled;

    @Value("${app.seed.default-password:Nhom17@2026}")
    private String defaultPassword;

    @Override
    @Transactional
    public void run(String... args) {
        if (!seedEnabled) {
            return;
        }
        User admin = seedUser("Quản trị viên PropHub", "admin@prophub.vn", "0901000001", Role.ADMIN);
        User agent = seedUser("Nguyễn Minh Hoàng (Môi giới)", "agent@prophub.vn", "0909888777", Role.AGENT);
        seedUser("Trần Thu Hà", "user@prophub.vn", "0912345678", Role.USER);

        Map<String, Category> categories = seedCategories();
        seedProperties(agent, admin, categories);
    }

    private User seedUser(String fullName, String email, String phone, Role role) {
        return userRepository.findByEmail(email).orElseGet(() -> {
            User user = User.builder()
                    .fullName(fullName)
                    .email(email)
                    .password(passwordEncoder.encode(defaultPassword))
                    .phone(phone)
                    .role(role)
                    .enabled(true)
                    .build();
            log.info("Seeding default {} account: {}", role, email);
            return userRepository.save(user);
        });
    }

    private Map<String, Category> seedCategories() {
        List<String> names = List.of(
                "Căn hộ chung cư",
                "Nhà phố / Nhà riêng",
                "Biệt thự",
                "Đất nền",
                "Văn phòng / Shophouse",
                "Phòng trọ"
        );
        for (String name : names) {
            String slug = FormatUtil.toSlug(name);
            if (!categoryRepository.existsBySlug(slug)) {
                categoryRepository.save(Category.builder().name(name).slug(slug).build());
            }
        }
        return categoryRepository.findAll().stream()
                .collect(Collectors.toMap(Category::getName, c -> c));
    }

    private void seedProperties(User agent, User admin, Map<String, Category> categories) {
        if (propertyRepository.count() > 0) {
            return;
        }
        log.info("Seeding sample properties across Hà Nội, TP.HCM, Đà Nẵng...");

        List<Property> samples = List.of(
                buildProperty(
                        "Căn hộ cao cấp Vinhomes Central Park 2PN view Landmark 81",
                        "Căn hộ tầng cao thoáng mát, nội thất nhập khẩu châu Âu đầy đủ. Tiện ích nội khu đẳng cấp gồm công viên 14ha ven sông Sài Gòn, hồ bơi, gym, trung tâm thương mại.",
                        BigDecimal.valueOf(5_200_000_000L), 82.5, 2, 2,
                        "208 Nguyễn Hữu Cảnh", "TP. Hồ Chí Minh", "Quận Bình Thạnh", "Phường 22",
                        10.7949, 106.7218, ListingType.SALE, PropertyStatus.APPROVED, "Sổ hồng riêng",
                        145L, categories.get("Căn hộ chung cư"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Nhà phố hiện đại 4 tầng mặt tiền đường Thảo Điền",
                        "Nhà mới xây thiết kế phong cách Địa Trung Hải, có gara ô tô và sân thượng BBQ. Khu vực nhiều chuyên gia nước ngoài sinh sống, tiện ở hoặc mở văn phòng.",
                        BigDecimal.valueOf(18_500_000_000L), 120.0, 4, 5,
                        "45 Xuân Thủy", "TP. Hồ Chí Minh", "TP. Thủ Đức", "Phường Thảo Điền",
                        10.8042, 106.7364, ListingType.SALE, PropertyStatus.APPROVED, "Sổ hồng hoàn công",
                        210L, categories.get("Nhà phố / Nhà riêng"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Cho thuê căn hộ The Sun Avenue 2PN full nội thất",
                        "Căn hộ mới bàn giao nội thất cao cấp, ban công hướng sông thoáng mát. Miễn phí hồ bơi, phòng gym, gần metro số 1 và trung tâm Quận 1 chỉ 10 phút di chuyển.",
                        BigDecimal.valueOf(16_500_000L), 75.0, 2, 2,
                        "28 Mai Chí Thọ", "TP. Hồ Chí Minh", "TP. Thủ Đức", "Phường An Phú",
                        10.7854, 106.7486, ListingType.RENT, PropertyStatus.APPROVED, "Hợp đồng dài hạn",
                        98L, categories.get("Căn hộ chung cư"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1484154218962-a197022b5858?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Biệt thự đơn lập khu Phú Mỹ Hưng sân vườn rộng",
                        "Biệt thự kiến trúc tân cổ điển, khuôn viên cây xanh mát mẻ, an ninh 24/7. Gần trường quốc tế SSIS, bệnh viện FV và Crescent Mall.",
                        BigDecimal.valueOf(42_000_000_000L), 310.0, 5, 6,
                        "Nguyễn Lương Bằng", "TP. Hồ Chí Minh", "Quận 7", "Phường Tân Phú",
                        10.7285, 106.7210, ListingType.SALE, PropertyStatus.APPROVED, "Sổ hồng chính chủ",
                        184L, categories.get("Biệt thự"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1613490493576-7fde63acd811?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Căn hộ 3PN Vinhomes Smart City Tây Mỗ view công viên",
                        "Căn góc 2 mặt thoáng, ánh sáng tự nhiên ngập tràn, đã lắp đặt đầy đủ điều hòa âm trần và tủ bếp thông minh. Phù hợp gia đình trẻ.",
                        BigDecimal.valueOf(4_350_000_000L), 94.0, 3, 2,
                        "Đại lộ Thăng Long", "Hà Nội", "Quận Nam Từ Liêm", "Phường Tây Mỗ",
                        21.0056, 105.7418, ListingType.SALE, PropertyStatus.APPROVED, "Sổ đỏ lâu dài",
                        132L, categories.get("Căn hộ chung cư"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1560185127-6ed189bf02f4?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Nhà riêng 5 tầng ngõ ô tô tránh phố Trung Kính Cầu Giấy",
                        "Vị trí trung tâm quận Cầu Giấy, nhà xây kiên cố có thang máy, tầng 1 kinh doanh hoặc làm văn phòng. Giao thông kết nối thuận tiện Trần Duy Hưng, Vũ Phạm Hàm.",
                        BigDecimal.valueOf(13_800_000_000L), 68.0, 4, 5,
                        "112 Trung Kính", "Hà Nội", "Quận Cầu Giấy", "Phường Yên Hòa",
                        21.0195, 105.7924, ListingType.SALE, PropertyStatus.APPROVED, "Sổ đỏ chính chủ",
                        167L, categories.get("Nhà phố / Nhà riêng"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1570129477492-45c003edd2be?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1564013799919-ab600027ffc6?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Cho thuê văn phòng hạng B mặt phố Lý Thường Kiệt Hoàn Kiếm",
                        "Sàn văn phòng trống suốt có thể chia phòng linh hoạt, hệ thống điều hòa trung tâm, hầm gửi xe rộng, lễ tân chuyên nghiệp.",
                        BigDecimal.valueOf(48_000_000L), 140.0, 0, 2,
                        "56 Lý Thường Kiệt", "Hà Nội", "Quận Hoàn Kiếm", "Phường Trần Hưng Đạo",
                        21.0245, 105.8473, ListingType.RENT, PropertyStatus.APPROVED, "Hợp đồng công ty",
                        76L, categories.get("Văn phòng / Shophouse"), admin,
                        List.of(
                                "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=1200&q=80",
                                "https://images.unsplash.com/photo-1497366811353-6870744d04b2?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Biệt thự ven hồ Tây Quảng An không gian yên tĩnh",
                        "Biệt thự 3 tầng kèm sân vườn tiểu cảnh, tầm nhìn trực diện hồ Tây, thích hợp an cư hoặc cho người nước ngoài thuê giá cao.",
                        BigDecimal.valueOf(55_000_000_000L), 260.0, 5, 5,
                        "Đặng Thai Mai", "Hà Nội", "Quận Tây Hồ", "Phường Quảng An",
                        21.0642, 105.8266, ListingType.SALE, PropertyStatus.APPROVED, "Sổ đỏ vĩnh viễn",
                        230L, categories.get("Biệt thự"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1600585154526-990dced4db0d?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Đất nền ven biển Mỹ Khê đường 10.5m Sơn Trà",
                        "Lô đất vuông vức cách bãi biển Mỹ Khê chỉ 300m, phù hợp xây khách sạn boutique, căn hộ dịch vụ hoặc đầu tư sinh lời dài hạn.",
                        BigDecimal.valueOf(9_600_000_000L), 150.0, 0, 0,
                        "Phạm Văn Đồng", "Đà Nẵng", "Quận Sơn Trà", "Phường An Hải Bắc",
                        16.0717, 108.2414, ListingType.SALE, PropertyStatus.APPROVED, "Sổ đỏ đất ở đô thị",
                        119L, categories.get("Đất nền"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1500382017468-9049fed747ef?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Cho thuê căn hộ Studio view biển Võ Nguyên Giáp Đà Nẵng",
                        "Studio thiết kế tối giản, đầy đủ bếp, máy giặt, ban công đón gió biển mỗi sáng. Bao phí quản lý, wifi tốc độ cao.",
                        BigDecimal.valueOf(9_500_000L), 42.0, 1, 1,
                        "120 Võ Nguyên Giáp", "Đà Nẵng", "Quận Ngũ Hành Sơn", "Phường Mỹ An",
                        16.0544, 108.2476, ListingType.RENT, PropertyStatus.APPROVED, "Hợp đồng 6-12 tháng",
                        87L, categories.get("Phòng trọ"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1536376072261-38c75010e6c9?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Shophouse trục chính ven sông Hàn Hải Châu (Chờ duyệt)",
                        "Shophouse 4 tầng vị trí đắc địa trung tâm Đà Nẵng, vỉa hè rộng 6m, thuận tiện mở showroom hoặc nhà hàng cao cấp.",
                        BigDecimal.valueOf(16_200_000_000L), 115.0, 3, 4,
                        "Bạch Đằng", "Đà Nẵng", "Quận Hải Châu", "Phường Hải Châu 1",
                        16.0678, 108.2244, ListingType.SALE, PropertyStatus.PENDING, "Sổ hồng riêng",
                        12L, categories.get("Văn phòng / Shophouse"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=1200&q=80"
                        )
                ),
                buildProperty(
                        "Phòng trọ cao cấp ban công rộng gần Đại học Bách Khoa (Chờ duyệt)",
                        "Phòng mới 100%, khóa vân tay, camera an ninh, giờ giấc tự do, có thang máy và chỗ để xe miễn phí.",
                        BigDecimal.valueOf(5_500_000L), 30.0, 1, 1,
                        "268 Lý Thường Kiệt", "TP. Hồ Chí Minh", "Quận 10", "Phường 14",
                        10.7721, 106.6579, ListingType.RENT, PropertyStatus.PENDING, "Hợp đồng linh hoạt",
                        8L, categories.get("Phòng trọ"), agent,
                        List.of(
                                "https://images.unsplash.com/photo-1554995207-c18c203602cb?auto=format&fit=crop&w=1200&q=80"
                        )
                )
        );

        propertyRepository.saveAll(samples);
    }

    private Property buildProperty(String title, String description, BigDecimal price, Double area,
                                   Integer bedrooms, Integer bathrooms, String address, String city,
                                   String district, String ward, Double lat, Double lng,
                                   ListingType listingType, PropertyStatus status, String legalStatus,
                                   Long viewsCount, Category category, User owner, List<String> imageUrls) {
        Property property = Property.builder()
                .title(title)
                .slug(FormatUtil.toSlug(title))
                .description(description)
                .price(price)
                .area(area)
                .bedrooms(bedrooms)
                .bathrooms(bathrooms)
                .address(address)
                .city(city)
                .district(district)
                .ward(ward)
                .latitude(lat)
                .longitude(lng)
                .listingType(listingType)
                .status(status)
                .legalStatus(legalStatus)
                .viewsCount(viewsCount)
                .category(category)
                .owner(owner)
                .build();

        for (int i = 0; i < imageUrls.size(); i++) {
            property.addImage(PropertyImage.builder()
                    .imageUrl(imageUrls.get(i))
                    .isPrimary(i == 0)
                    .build());
        }
        return property;
    }
}
