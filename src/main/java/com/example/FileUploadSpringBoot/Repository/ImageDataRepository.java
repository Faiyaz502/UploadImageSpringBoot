package com.example.FileUploadSpringBoot.Repository;

import com.example.FileUploadSpringBoot.Entity.ImageData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface ImageDataRepository extends JpaRepository<ImageData, Long> {
}