package com.fileupload.filehandeling.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FileUploadException.class)
    public String GlobalExceptionHandler(FileUploadException ex, Model model){
        model.addAttribute("error", ex.getMessage());
        return "upload";
    }
}
