package com.fileupload.filehandeling.dto;

import org.springframework.web.multipart.MultipartFile;

public class FileRequestDTO {

    private MultipartFile file;

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
