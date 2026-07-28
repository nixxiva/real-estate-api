package com.realestate.api.service;

import com.realestate.api.entity.Inquiry;
import com.realestate.api.repository.InquiryRepository;
import org.springframework.stereotype.Service;

@Service
public class InquiryService {

    private final InquiryRepository inquiryRepository;

    public InquiryService(InquiryRepository inquiryRepository){
        this.inquiryRepository = inquiryRepository;
    }

    public Inquiry saveInquiry(Inquiry inquiry){
        return inquiryRepository.save(inquiry);
    }
}
