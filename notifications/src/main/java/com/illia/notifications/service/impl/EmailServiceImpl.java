package com.illia.notifications.service.impl;

import com.illia.notifications.model.OrderCreatedEvent;
import com.illia.notifications.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendOrderCreatedEmail(String to, OrderCreatedEvent event) {
        var message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Order Created: " + event.orderId());

        var body = new StringBuilder();
        body.append("Order ID: ").append(event.orderId()).append("\n");
        body.append("Customer ID: ").append(event.customerId()).append("\n");
        body.append("Occurred At: ").append(event.occurredAt()).append("\n\n");
        body.append("Items:\n");

        for (var item : event.items()) {
            body.append("- ")
                    .append(item.productName())
                    .append(" | Qty: ").append(item.quantity())
                    .append(" | Unit: ").append(item.unitPrice())
                    .append(" | Total: ").append(item.totalPrice())
                    .append("\n");
        }
        System.out.println("Sending to: " + to);
        System.out.println(body);
        message.setText(body.toString());
        mailSender.send(message);
    }
}