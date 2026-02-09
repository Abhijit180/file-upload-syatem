package com.fileupload.filehandeling.repository;

import com.fileupload.filehandeling.entity.FileDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<FileDocument, Long> {
}
