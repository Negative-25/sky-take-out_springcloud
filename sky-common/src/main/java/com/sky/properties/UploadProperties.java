package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "sky.upload")
@Data
public class UploadProperties {

    private long maxFileSize = 2 * 1024 * 1024L;

    private int maxFileNameLength = 120;

    private List<String> allowedImageExtensions = new ArrayList<>(
            Arrays.asList("jpg", "jpeg", "png", "gif")
    );

    private List<String> allowedContentTypes = new ArrayList<>(
            Arrays.asList("image/jpeg", "image/png", "image/gif")
    );
}
