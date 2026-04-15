package com.shalion.education.controller;

import com.shalion.education.dto.ResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/schools")
public class SchoolController {

    @GetMapping("/fetch")
    public ResponseEntity<String> getSchool() {
        return ResponseEntity.status(HttpStatus.OK).body("hello world!");
    }
}
