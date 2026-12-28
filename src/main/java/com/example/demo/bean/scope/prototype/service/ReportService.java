package com.example.demo.bean.scope.prototype.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ReportService {

    public ReportService() {
        System.out.println("ReportService Object Created");
    }

    public void generateReport() {
        System.out.println("Generating report...");
    }
}
