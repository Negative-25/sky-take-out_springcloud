package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.properties.UploadProperties;
import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import com.sky.utils.UploadSecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/admin/common")
@Api(tags = "Common API")
@Slf4j
public class CommonController {

    @Autowired
    private AliOssUtil aliOssUtil;

    @Autowired
    private UploadProperties uploadProperties;

    @PostMapping("/upload")
    @ApiOperation("Upload image")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        log.info("file upload requested, originalFilename={}, size={}, contentType={}",
                file == null ? null : file.getOriginalFilename(),
                file == null ? null : file.getSize(),
                file == null ? null : file.getContentType());

        try {
            UploadSecurityUtils.UploadPayload payload = UploadSecurityUtils.validateImage(file, uploadProperties);
            String filePath = aliOssUtil.upload(payload.getBytes(), payload.getObjectName(), payload.getContentType());
            return Result.success(filePath);
        } catch (IOException | IllegalStateException e) {
            log.error("file upload failed, originalFilename={}", file == null ? null : file.getOriginalFilename(), e);
            return Result.error(MessageConstant.UPLOAD_FAILED);
        }
    }
}
