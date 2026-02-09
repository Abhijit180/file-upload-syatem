package com.fileupload.filehandeling.service;

import com.fileupload.filehandeling.dto.FileResponseDTO;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    public FileResponseDTO uploadFile(MultipartFile file);
}
