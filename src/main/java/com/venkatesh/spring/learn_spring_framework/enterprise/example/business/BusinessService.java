package com.venkatesh.spring.learn_spring_framework.enterprise.example.business;

import com.venkatesh.spring.learn_spring_framework.enterprise.example.data.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.xml.crypto.Data;
import java.util.List;

@Component
public class BusinessService {
    private DataService dataService;

    @Autowired
    public BusinessService(DataService dataService) {
        System.out.println("Constructor injection");
        this.dataService = dataService;
    }

    public long calcSum() {
        List<Integer> data = dataService.getData();
        return data.stream().reduce(Integer::sum).get();
    }
}
