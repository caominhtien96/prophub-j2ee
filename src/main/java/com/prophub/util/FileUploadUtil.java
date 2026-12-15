package com.prophub.util;

import com.prophub.exception.BadRequestException;
import org.springframework.web.multipart.MultipartFile;

import java.util.Set;
import java.util.UUID;

public final class FileUploadUtil {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "webp", "gif");
    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "image/jpeg", "image/png", "image/webp", "image/gif"
    );

    private FileUploadUtil() {
    }

    public static void validateImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return;
        }
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase())) {
            throw new BadRequestException("Chỉ chấp nhận tệp ảnh định dạng JPG, PNG, WEBP hoặc GIF.");
        }
        String ext = extractExtension(file.getOriginalFilename());
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new BadRequestException("Phần mở rộng tệp ảnh không hợp lệ: " + ext);
        }
    }

    public static String generateUniqueFileName(String originalFilename) {
        String ext = extractExtension(originalFilename);
        return UUID.randomUUID().toString().replace("-", "") + "." + ext;
    }

    public static String extractExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "jpg";
        }
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
    }
}
