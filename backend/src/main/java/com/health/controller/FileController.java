package com.health.controller;

import com.health.utils.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class FileController {

    @PostMapping("/upload")
    public Result<Map<String, String>> upload(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        if (file.isEmpty()) {
            return Result.error("上传文件为空");
        }

        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString().replace("-", "") + suffix;

        String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String uploadPath = System.getProperty("user.dir") + "/upload/" + datePath;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File destFile = new File(uploadPath + "/" + newFilename);
        try {
            file.transferTo(destFile);
        } catch (IOException e) {
            return Result.error("上传失败：" + e.getMessage());
        }

        String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
                + "/upload/" + datePath + "/" + newFilename;

        Map<String, String> map = new HashMap<>();
        map.put("url", url);
        map.put("filename", newFilename);
        return Result.success(map);
    }
}
