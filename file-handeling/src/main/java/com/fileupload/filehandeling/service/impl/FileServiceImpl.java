package com.fileupload.filehandeling.service.impl;

import com.fileupload.filehandeling.dto.FileResponseDTO;
import com.fileupload.filehandeling.entity.FileDocument;
import com.fileupload.filehandeling.exception.FileUploadException;
import com.fileupload.filehandeling.mapper.FileMapper;
import com.fileupload.filehandeling.repository.FileRepository;
import com.fileupload.filehandeling.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FileServiceImpl implements FileService {
    @Value("${file.upload-dir}")
    private String uploadDir;
    @Autowired
    private FileRepository fileRepository;

    @Override
    public FileResponseDTO uploadFile(MultipartFile file) {
        if(file.isEmpty()){
            throw new FileUploadException("File cannot be Empty");
        }

        try {
            File directory = new File(uploadDir);
            if (!directory.exists()) {directory.mkdir();}

            String filePath = uploadDir + "/" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            FileDocument doc = FileMapper.toEntity(
                    file.getOriginalFilename(),
                    file.getContentType(),
                    filePath,
                    file.getSize());

            FileDocument saved  = fileRepository.save(doc);
            return FileMapper.toDTO(saved);

        } catch (IOException e) {
        e.printStackTrace();   // 👈 ADD THIS
        throw new FileUploadException("File upload Failed: " + e.getMessage());
    }

}
}
