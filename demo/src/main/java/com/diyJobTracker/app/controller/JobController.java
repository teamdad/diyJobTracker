package com.diyJobTracker.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class JobController {
    @RequestMapping
    public String listAllJobs() {
        return "index";
    }

    @RequestMapping("/add")
    public String addJob() {
        return "addJob";
    }

    @RequestMapping("/edit")
    public String editJob() {
        return "editJob";
    }

    @RequestMapping("/delete")
    public String deleteJob() {
        return "deleteJob";
    }
}
