package com.wzgai.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {

    // ✅ Updated path (always use / for Java path safety)
    private final String STORAGE_PATH = "K:/BenjourImageStorage/";

    public String storeFile(MultipartFile file, String folderName) {

        try {
            // Create folder structure
            String fullPath = STORAGE_PATH + folderName + "/";
            File directory = new File(fullPath);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String filePath = fullPath + System.currentTimeMillis() + "_" + file.getOriginalFilename();

            Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

            return filePath; // return file location

        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to store file: " + e.getMessage());
        }
    }
}
