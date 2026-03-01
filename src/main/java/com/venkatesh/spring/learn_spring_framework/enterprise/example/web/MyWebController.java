package com.venkatesh.spring.learn_spring_framework.enterprise.example.web;

import com.venkatesh.spring.learn_spring_framework.enterprise.example.business.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyWebController {
    @Autowired
    private BusinessService businessService;

    public MyWebController(BusinessService businessService) {
        System.out.println("Constructor injection");
        this.businessService = businessService;
    }

    public long returnValueFromBusinessService() {
        return businessService.calcSum();
    }
}

