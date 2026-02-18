package com.demo.springcore.dto;

import jakarta.validation.constraints.NotBlank;

public class HelloRequest {

    @NotBlank(message = "Name must not be empty")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
