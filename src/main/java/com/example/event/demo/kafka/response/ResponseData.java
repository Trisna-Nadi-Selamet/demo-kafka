package com.example.event.demo.kafka.response;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseData {

    private Boolean error;
    private String message;
    private String status;
    private HashMap<String, Object> data;

}
