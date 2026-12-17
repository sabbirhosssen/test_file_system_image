package com.sabbirhosssen.internalworking.controller;


import com.sabbirhosssen.internalworking.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/image")
public class Imagecontroller {
    @Autowired
    private StorageService service;

    @PostMapping
    public ResponseEntity<?> uploadImage (@RequestParam("image")MultipartFile file)throws IOException {
        String uploadImage = service.uploadImage(file);
        return ResponseEntity.status(HttpStatus.OK)
                .body(uploadImage);
    }


    @GetMapping("/{fileName}")
    public ResponseEntity<?> DownloadImage(@PathVariable String fileName)throws IOException {
        byte[] images=service.DownloadImage(fileName);


        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.valueOf("image/png"))
                .body(images);
    }
    @PostMapping("/fileSystem")
    public ResponseEntity<?> uploadImageToFileSystem (@RequestParam("image")MultipartFile file)throws IOException {
        String uploadImage = service.uploadImageToFileSystem(file);
        return ResponseEntity.status(HttpStatus.OK)
                .body(uploadImage);
    }


    @GetMapping("/fileSystem/{fileName}")
    public ResponseEntity<?> DownloadImageToFileSystem(@PathVariable String fileName) throws IOException {
        byte[] imageData=service.downloadImageToFileSystem(fileName);


        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.valueOf("image/png"))
                .body(imageData);
    }

}
