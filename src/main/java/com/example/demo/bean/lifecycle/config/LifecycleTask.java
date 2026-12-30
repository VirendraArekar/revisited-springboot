package com.example.demo.bean.lifecycle.config;

public class LifecycleTask {

    public LifecycleTask() {
        System.out.println("LifecycleTask constructor");
    }

    public void customInit() {
        System.out.println("LifecycleTask custom init method");
    }

    public void execute() {
        System.out.println("LifecycleTask executing...");
    }

    public void customDestroy() {
        System.out.println("LifecycleTask custom destroy method");
    }
}
