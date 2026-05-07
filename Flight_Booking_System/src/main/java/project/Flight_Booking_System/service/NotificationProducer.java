package project.Flight_Booking_System.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import project.Flight_Booking_System.DTO.NotificationDTO;

@Service
public class NotificationProducer {

    @Autowired
    private JmsTemplate jmsTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String QUEUE = "notification.queue";

    public void sendNotification(NotificationDTO dto) {
        try {
            String jsonMessage = objectMapper.writeValueAsString(dto);


            jmsTemplate.convertAndSend(QUEUE, jsonMessage);

        } catch (Exception e) {
            throw new RuntimeException("Failed to send JMS message", e);
        }
    }
}