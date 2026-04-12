package com.sky.utils;

import com.sky.exception.FileUploadValidationException;
import com.sky.properties.UploadProperties;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public final class UploadSecurityUtils {

    private static final DateTimeFormatter DATE_PATH_FORMATTER = DateTimeFormatter.ofPattern("yyyy/MM/dd");
    private static final Map<String, String> CONTENT_TYPE_MAPPING = new HashMap<>();

    static {
        CONTENT_TYPE_MAPPING.put("jpg", "image/jpeg");
        CONTENT_TYPE_MAPPING.put("jpeg", "image/jpeg");
        CONTENT_TYPE_MAPPING.put("png", "image/png");
        CONTENT_TYPE_MAPPING.put("gif", "image/gif");
    }

    private UploadSecurityUtils() {
    }

    public static UploadPayload validateImage(MultipartFile file, UploadProperties uploadProperties) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new FileUploadValidationException("Upload file must not be empty");
        }

        if (file.getSize() > uploadProperties.getMaxFileSize()) {
            throw new FileUploadValidationException("Upload file exceeds max size: " + formatFileSize(uploadProperties.getMaxFileSize()));
        }

        String originalFilename = extractSafeFilename(file.getOriginalFilename());
        if (!StringUtils.hasText(originalFilename)) {
            throw new FileUploadValidationException("Upload filename is required");
        }

        if (originalFilename.length() > uploadProperties.getMaxFileNameLength()) {
            throw new FileUploadValidationException("Upload filename is too long");
        }

        String extension = getExtension(originalFilename);
        if (!StringUtils.hasText(extension)) {
            throw new FileUploadValidationException("Upload file extension is required");
        }

        extension = extension.toLowerCase(Locale.ROOT);
        if (!uploadProperties.getAllowedImageExtensions().contains(extension)) {
            throw new FileUploadValidationException("Only jpg, jpeg, png, and gif images are allowed");
        }

        String contentType = normalizeContentType(file.getContentType(), extension);
        if (!uploadProperties.getAllowedContentTypes().contains(contentType)) {
            throw new FileUploadValidationException("Upload content type is not allowed");
        }

        byte[] bytes = file.getBytes();
        if (!isReadableImage(bytes)) {
            throw new FileUploadValidationException("Upload file is not a valid image");
        }

        String objectName = "images/" + LocalDate.now().format(DATE_PATH_FORMATTER)
                + "/" + UUID.randomUUID().toString().replace("-", "")
                + "." + extension;

        return new UploadPayload(bytes, objectName, contentType, originalFilename);
    }

    private static String extractSafeFilename(String originalFilename) {
        if (!StringUtils.hasText(originalFilename)) {
            return "";
        }

        String normalized = originalFilename.replace("\\", "/").trim();
        int index = normalized.lastIndexOf("/");
        return index >= 0 ? normalized.substring(index + 1) : normalized;
    }

    private static String getExtension(String filename) {
        int index = filename.lastIndexOf(".");
        if (index < 0 || index == filename.length() - 1) {
            return "";
        }
        return filename.substring(index + 1);
    }

    private static String normalizeContentType(String contentType, String extension) {
        if (StringUtils.hasText(contentType)) {
            return contentType.trim().toLowerCase(Locale.ROOT);
        }
        return CONTENT_TYPE_MAPPING.getOrDefault(extension, "application/octet-stream");
    }

    private static boolean isReadableImage(byte[] bytes) throws IOException {
        return ImageIO.read(new ByteArrayInputStream(bytes)) != null;
    }

    private static String formatFileSize(long size) {
        long sizeInMb = size / (1024 * 1024);
        if (sizeInMb > 0) {
            return sizeInMb + "MB";
        }
        long sizeInKb = size / 1024;
        return Math.max(sizeInKb, 1) + "KB";
    }

    public static final class UploadPayload {
        private final byte[] bytes;
        private final String objectName;
        private final String contentType;
        private final String originalFilename;

        public UploadPayload(byte[] bytes, String objectName, String contentType, String originalFilename) {
            this.bytes = bytes;
            this.objectName = objectName;
            this.contentType = contentType;
            this.originalFilename = originalFilename;
        }

        public byte[] getBytes() {
            return bytes;
        }

        public String getObjectName() {
            return objectName;
        }

        public String getContentType() {
            return contentType;
        }

        public String getOriginalFilename() {
            return originalFilename;
        }
    }
}
