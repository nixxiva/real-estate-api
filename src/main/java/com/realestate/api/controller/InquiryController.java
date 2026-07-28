package com.realestate.api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.realestate.api.entity.Inquiry;
import com.realestate.api.service.InquiryService;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = {"http://127.0.0.1:5500","http://localhost:5500",,
        "https://nixxiva.github.io"})
@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    public InquiryController(InquiryService inquiryService){
        this.inquiryService = inquiryService;
    }

    @PostMapping
    public Inquiry createInquiry(@RequestBody Inquiry inquiry){
        return inquiryService.saveInquiry(inquiry);
    }

    public InquiryService getInquiryService(){
        return inquiryService;
    }

}
