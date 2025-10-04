package com.example.FileUploadSpringBoot.Controller;

import com.example.FileUploadSpringBoot.Entity.FileData;
import com.example.FileUploadSpringBoot.Service.FileDataService;
import com.example.FileUploadSpringBoot.dtos.FileInfo;
import com.example.FileUploadSpringBoot.dtos.ResponseMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/image")
@RequiredArgsConstructor
public class FileDataController {

    private final FileDataService fileDataService;


    @PostMapping(value = "/fileSystem",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadImageToFileSystem(@RequestParam("image")MultipartFile file){

        String message = "";

        try {
            String uploadImage = fileDataService.uploadImaggeToFileSystem(file);

            message = "Upaloaded the file successfully :"+file.getOriginalFilename();

            return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(message));


        } catch (IOException e) {

            message = "Could not upload the file : "+file.getOriginalFilename()+". Error" + e.getMessage();

            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseMessage(message));
        }


    }

    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<?> downlaodImage(@PathVariable String fileName) throws IOException {

        byte[] imageData = fileDataService.downloadImageFromFileSystem(fileName);

        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png"))
                .body(imageData);



    }

    @GetMapping("/getAll")
    public ResponseEntity<?> AllImage(){

       List<FileInfo> files = fileDataService.findAllImage();

       return ResponseEntity.status(HttpStatus.OK).body(files);

    }




}
