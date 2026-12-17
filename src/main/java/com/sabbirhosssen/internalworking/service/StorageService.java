package com.sabbirhosssen.internalworking.service;

import com.sabbirhosssen.internalworking.entity.FileData;
import com.sabbirhosssen.internalworking.entity.ImageData;
import com.sabbirhosssen.internalworking.repository.FileDataRepository;
import com.sabbirhosssen.internalworking.repository.StorageRepository;
import com.sabbirhosssen.internalworking.util.ImageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;

@Service
public class StorageService {

    @Autowired
    private StorageRepository repository;
    @Autowired
    private FileDataRepository fileDataRepository;

    private final String FOLDER_PATH = "/home/kali/projects/SpringBoot/internalworking/fileImages/";

    public String uploadImage(MultipartFile file) throws IOException {

        ImageData imageData = repository.save(ImageData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .imageData(ImageUtil.compressImage(file.getBytes())).build());
        if (imageData != null){
            return "file uploaded successfully :"+file.getOriginalFilename();
        }else {
            return null;
        }
    }

    public byte[] DownloadImage(String fileName){
        Optional<ImageData> dbImageData = repository.findByName(fileName);
        byte[] images=ImageUtil.decompressImage(dbImageData.get().getImageData());

        return images;
    }

    public String uploadImageToFileSystem(MultipartFile file) throws IOException {
        String filePath = FOLDER_PATH + file.getOriginalFilename();

        FileData fileData=fileDataRepository.save(FileData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .filePath(filePath).build());

        file.transferTo(new File(filePath));

        if (fileData != null) {
            return "file uploaded successfully : " + filePath;
        }
        return null;
    }

    public byte[] downloadImageToFileSystem(String fileName) throws IOException {
        Optional<FileData> fileData = fileDataRepository.findByName(fileName);
        String filePath=fileData.get().getFilePath();
        byte[] images = Files.readAllBytes(new File(filePath).toPath());
        return images;
    }



}
