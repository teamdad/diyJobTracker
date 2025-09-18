package com.diyJobTracker.app.service;

import org.springframework.stereotype.Service;

@Service
class JobManageService {


    private final JobManageService jobManageService;

    JobManageService(JobManageService jobManageService) {
        this.jobManageService = jobManageService;
    }
}
