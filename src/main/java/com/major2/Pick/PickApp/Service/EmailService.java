package com.major2.Pick.PickApp.Service;

public interface EmailService {

    public void sendEmail(String toSend,String body,String title);
    public void sendEmailTAll(String[] toSend, String body, String subject) ;

    }
