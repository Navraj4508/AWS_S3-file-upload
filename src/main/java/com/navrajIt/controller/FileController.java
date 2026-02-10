package com.navrajIt.controller;

import com.navrajIt.entity.FileDocument;
import com.navrajIt.service.S3FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final S3FileService s3FileService;

    public FileController(S3FileService s3FileService) {
        this.s3FileService = s3FileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<FileDocument> upload(
            @RequestParam("file") MultipartFile file) throws Exception {

        return ResponseEntity.ok(s3FileService.uploadFile(file));
    }
}
