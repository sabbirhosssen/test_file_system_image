package com.sabbirhosssen.internalworking.repository;

import com.sabbirhosssen.internalworking.entity.FileData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FileDataRepository extends JpaRepository<FileData,Integer> {

    Optional<FileData> findByName(String name);
}
