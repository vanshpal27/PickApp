package com.major2.Pick.PickApp.Exception;

public class ResourceNotFoundException extends  RuntimeException{

    public ResourceNotFoundException()
    {
        super("ResourceNotFoundException!!");
    }

    public  ResourceNotFoundException(String message)
    {
        super(message);
    }
}
