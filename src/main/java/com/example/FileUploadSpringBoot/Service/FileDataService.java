package com.example.FileUploadSpringBoot.Service;

import com.example.FileUploadSpringBoot.Entity.FileData;
import com.example.FileUploadSpringBoot.Repository.FileDataRepository;
import com.example.FileUploadSpringBoot.dtos.FileInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FileDataService {
    @Autowired
    private FileDataRepository fileDataRepository;

    private final String FOLDER_PATH = "F:\\Spring Boot\\Projects\\Image\\";


    public String uploadImaggeToFileSystem(MultipartFile file) throws IOException {

                String originalFilename = file.getOriginalFilename();
        String extension = "";

        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        String uniqueFileName = UUID.randomUUID().toString() + extension;
        String filePath = FOLDER_PATH + uniqueFileName;

//        String filePath = FOLDER_PATH+file.getOriginalFilename();

        FileData fileData = fileDataRepository.save(
                FileData.builder()
                        .name(uniqueFileName)
                        .type(file.getContentType())
                        .filePath(filePath)
                        .build()) ;

        FileData saved = fileDataRepository.save(fileData);

        file.transferTo(new File(filePath));


        return "File Upload Succesfully : "+saved.getFilePath();



    }

    public byte[] downloadImageFromFileSystem(String fileName) throws IOException {

        FileData fileData = fileDataRepository.findByName(fileName);

        if(fileData == null){
            throw new RuntimeException("File not found:" + fileName);
        }

        return Files.readAllBytes(new File(fileData.getFilePath()).toPath());

    }


    public List<FileInfo> findAllImage() {
        List<FileInfo> infos = new ArrayList<>();

        List<FileData> files = fileDataRepository.findAll();

        for (FileData fileData : files) {
            Path path = Path.of(fileData.getFilePath());
            if (Files.exists(path)) {
                try {
                    byte[] image = Files.readAllBytes(path);
                    infos.add(new FileInfo(fileData.getName(), fileData.getFilePath(), image));
                } catch (IOException e) {
                    // Log error but don't break the entire loop
                    System.err.println("Failed to read file: " + fileData.getFilePath() + " -> " + e.getMessage());
                }
            } else {
                // Log missing file instead of breaking everything
                System.err.println("File not found: " + fileData.getFilePath());
            }
        }

        return infos;
    }

}
