package com.lakshman.banking_application.service.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServicepImpl {

    @Autowired
    private JavaMailSender mailSender;

    public void sendCustomerWelcomeMail(String toEmail,String password, String customerName, String accountNumber) {
        String subject = "Welcome to Prime National Bank!  \n Your Credentials";
        String message = "Hello " + customerName + ",\n\n"
                + "Your account has been created successfully.\n"
                + "Your Account Number: " + accountNumber + "\n\n"
                + "Your Gmail: " + toEmail + "\n\n"
                + "Your Password: " + password + "\n\n"
                + "Thank you for choosing our bank.\n"
                + "Regards,\n Prime National Bank \n Lakshman Rao Nandupilli \n CEO & SDE";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject(subject);
        mail.setText(message);

        mailSender.send(mail);
    }
}