package com.example.demo.bean.lifecycle.service;

import com.example.demo.bean.lifecycle.repository.EmployeeRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService implements
        BeanNameAware,
        BeanFactoryAware,
        ApplicationContextAware,
        InitializingBean,
        DisposableBean {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        System.out.println("2. EmployeeService constructor");
        this.employeeRepository = employeeRepository;
    }

    // Aware callback
    @Override
    public void setBeanName(String name) {
        System.out.println("3. BeanNameAware: " + name);
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        System.out.println("4. BeanFactoryAware callback");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        System.out.println("5. ApplicationContextAware callback");
    }

    // Initialization callback 1
    @PostConstruct
    public void postConstruct() {
        System.out.println("7. @PostConstruct called");
    }

    // Initialization callback 2
    @Override
    public void afterPropertiesSet() {
        System.out.println("8. afterPropertiesSet() called");
    }

    // Initialization callback 3
    public void customInit() {
        System.out.println("9. Custom init method called");
    }

    public void processEmployee() {
        System.out.println("Employee service is running...");
        employeeRepository.save();
    }

    // Destruction callback 1
    @PreDestroy
    public void preDestroy() {
        System.out.println("11. @PreDestroy called");
    }

    // Destruction callback 2
    @Override
    public void destroy() {
        System.out.println("12. destroy() called");
    }

    // Destruction callback 3
    public void customDestroy() {
        System.out.println("13. Custom destroy method called");
    }
}
