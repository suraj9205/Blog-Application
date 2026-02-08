package com.suraj.blog.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException{

    String name;
    String msg;

    long timestamp;

    public ResourceNotFoundException(String name, String msg, long timestamp) {
        super(String.format("%s not found with %s : %l",name,msg,timestamp));
        this.name = name;
        this.msg = msg;
        this.timestamp = timestamp;
    }
}