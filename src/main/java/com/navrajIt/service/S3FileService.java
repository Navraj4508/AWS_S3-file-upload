package com.navrajIt.service;

import com.navrajIt.entity.FileDocument;
import com.navrajIt.repo.FileDocumentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
public class S3FileService {

    private final S3Client s3Client;
    private final FileDocumentRepository repository;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    public S3FileService(S3Client s3Client, FileDocumentRepository repository) {
        this.s3Client = s3Client;
        this.repository = repository;
    }

    public FileDocument uploadFile(MultipartFile file) throws IOException {

        String key = UUID.randomUUID() + "_" + file.getOriginalFilename();

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(file.getContentType())
                .build();

        s3Client.putObject(request,
                software.amazon.awssdk.core.sync.RequestBody
                        .fromBytes(file.getBytes()));

        String fileUrl =
                "https://" + bucketName + ".s3.amazonaws.com/" + key;

        FileDocument document = FileDocument.builder()
                .fileName(file.getOriginalFilename())
                .fileType(file.getContentType())
                .fileSize(file.getSize())
                .s3Url(fileUrl)
                .build();

        return repository.save(document);
    }
}
