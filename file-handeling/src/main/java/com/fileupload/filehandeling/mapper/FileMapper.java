package com.fileupload.filehandeling.mapper;

import com.fileupload.filehandeling.dto.FileResponseDTO;
import com.fileupload.filehandeling.entity.FileDocument;

import java.time.LocalDateTime;

public class FileMapper {
    public static FileDocument toEntity(String fileName, String fileType,
                                        String filePath, Long fileSize) {

        FileDocument doc = new FileDocument();
        doc.setFileName(fileName);
        doc.setFileType(fileType);
        doc.setFilePath(filePath);
        doc.setFileSize(fileSize);
        doc.setUploadedAt(LocalDateTime.now());
        return doc;
    }

    public static FileResponseDTO toDTO(FileDocument doc) {
        FileResponseDTO dto = new FileResponseDTO();
        dto.setId(doc.getId());
        dto.setFileName(doc.getFileName());
        dto.setFileType(doc.getFileType());
        dto.setFileSize(doc.getFileSize());
        dto.setUploadedAt(doc.getUploadedAt());
        return dto;
    }
}
