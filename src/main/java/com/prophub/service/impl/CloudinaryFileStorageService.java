package com.prophub.service.impl;

import com.prophub.exception.BadRequestException;
import com.prophub.service.FileStorageService;
import com.prophub.util.FileUploadUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * Service dự phòng sẵn cho tích hợp Cloudinary khi người dùng cấu hình
 * app.storage.provider=cloudinary cùng CLOUDINARY_CLOUD_NAME, CLOUDINARY_API_KEY, CLOUDINARY_API_SECRET.
 */
@Service
@ConditionalOnProperty(name = "app.storage.provider", havingValue = "cloudinary")
@Slf4j
public class CloudinaryFileStorageService implements FileStorageService {

    @Value("${app.storage.cloudinary.cloud-name:}")
    private String cloudName;

    @Value("${app.storage.cloudinary.api-key:}")
    private String apiKey;

    @Value("${app.storage.cloudinary.api-secret:}")
    private String apiSecret;

    @Override
    public String store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        FileUploadUtil.validateImage(file);
        if (cloudName.isBlank() || apiKey.isBlank() || apiSecret.isBlank()) {
            throw new BadRequestException(
                    "Chưa cấu hình đầy đủ biến môi trường Cloudinary (CLOUDINARY_CLOUD_NAME, CLOUDINARY_API_KEY, CLOUDINARY_API_SECRET).");
        }
        log.info("Cloudinary provider configured for cloud '{}'", cloudName);
        throw new BadRequestException("Vui lòng thêm dependency cloudinary-http44 hoặc chuyển app.storage.provider=local.");
    }

    @Override
    public List<String> storeAll(List<MultipartFile> files) {
        List<String> urls = new ArrayList<>();
        if (files == null) {
            return urls;
        }
        for (MultipartFile file : files) {
            if (file != null && !file.isEmpty()) {
                urls.add(store(file));
            }
        }
        return urls;
    }

    @Override
    public void delete(String fileUrl) {
        log.debug("Skipping Cloudinary delete for {}", fileUrl);
    }
}
