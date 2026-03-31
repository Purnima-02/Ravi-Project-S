package com.UpgradeU.Service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URL;

@Service
public class S3Service {

    @Autowired
    private AmazonS3 s3Client;

    @Value("${aws.s3.bucket.name}")
    private String bucketName;

    public String uploadFile(String folderPath, MultipartFile file) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename().replace(" ", "_");
        String objectKey = folderPath + "/" + fileName;
        
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(file.getContentType());
        metadata.setContentLength(file.getSize());

        s3Client.putObject(new PutObjectRequest(bucketName, objectKey, file.getInputStream(), metadata));

        URL s3Url = s3Client.getUrl(bucketName, objectKey);
        return s3Url.toString();
    }

    public void deleteFile(String fileUrl) {
        if (fileUrl != null && fileUrl.contains("amazonaws.com")) {
            try {
                // Extract object key from URL
                URL url = new URL(fileUrl);
                String objectKey = url.getPath();
                if (objectKey.startsWith("/")) {
                    objectKey = objectKey.substring(1);
                }
                
                // if the bucket name is part of the path (path-style url), remove it
                if (objectKey.startsWith(bucketName + "/")) {
                    objectKey = objectKey.substring(bucketName.length() + 1);
                }

                s3Client.deleteObject(bucketName, objectKey);
            } catch (Exception e) {
                System.err.println("Failed to delete from S3: " + e.getMessage());
            }
        }
    }
}
