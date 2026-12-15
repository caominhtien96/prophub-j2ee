package com.prophub.service.impl;

import com.prophub.exception.BadRequestException;
import com.prophub.service.FileStorageService;
import com.prophub.util.FileUploadUtil;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

@Service
@ConditionalOnProperty(name = "app.storage.provider", havingValue = "local", matchIfMissing = true)
@Slf4j
public class LocalFileStorageService implements FileStorageService {

    @Value("${app.storage.upload-dir:uploads}")
    private String uploadDir;

    private Path rootLocation;

    @PostConstruct
    public void init() {
        this.rootLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.rootLocation);
        } catch (IOException e) {
            throw new IllegalStateException("Không thể khởi tạo thư mục lưu trữ ảnh: " + rootLocation, e);
        }
    }

    @Override
    public String store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        FileUploadUtil.validateImage(file);
        String fileName = FileUploadUtil.generateUniqueFileName(file.getOriginalFilename());
        Path destination = this.rootLocation.resolve(fileName).normalize();
        if (!destination.startsWith(this.rootLocation)) {
            throw new BadRequestException("Đường dẫn tệp không hợp lệ.");
        }
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            return "/uploads/" + fileName;
        } catch (IOException e) {
            throw new BadRequestException("Lỗi khi lưu tệp ảnh: " + e.getMessage());
        }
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
        if (fileUrl == null || !fileUrl.startsWith("/uploads/")) {
            return;
        }
        String fileName = fileUrl.substring("/uploads/".length());
        Path target = this.rootLocation.resolve(fileName).normalize();
        if (target.startsWith(this.rootLocation)) {
            try {
                Files.deleteIfExists(target);
            } catch (IOException e) {
                log.warn("Không thể xóa tệp cục bộ {}: {}", target, e.getMessage());
            }
        }
    }
}
