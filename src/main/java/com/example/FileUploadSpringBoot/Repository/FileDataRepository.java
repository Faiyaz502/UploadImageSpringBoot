package com.example.FileUploadSpringBoot.Repository;

import com.example.FileUploadSpringBoot.Entity.FileData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface FileDataRepository extends JpaRepository<FileData, Long> {

    FileData findByName(String fileName);

}