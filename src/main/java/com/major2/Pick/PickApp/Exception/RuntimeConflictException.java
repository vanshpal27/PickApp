package com.major2.Pick.PickApp.Exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


public class RuntimeConflictException extends RuntimeException {

    public RuntimeConflictException(String message)
    {
        super(message);
    }

    public  RuntimeConflictException()
    {
        super("RuntimeConflictException!!");
    }
}
