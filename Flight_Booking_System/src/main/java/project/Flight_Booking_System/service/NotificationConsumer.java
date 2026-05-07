package project.Flight_Booking_System.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;
import project.Flight_Booking_System.DTO.NotificationDTO;
import project.Flight_Booking_System.model.Notification;
import project.Flight_Booking_System.model.UserModel;
import project.Flight_Booking_System.repository.NotificationRepository;
import project.Flight_Booking_System.repository.UserRepository;

import java.util.Date;

@Service
public class NotificationConsumer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @JmsListener(destination = "notification.queue")
    public void consume(String message) {

        try {
            NotificationDTO dto = objectMapper.readValue(message, NotificationDTO.class);

            UserModel user = userRepository.findById(dto.getUserId()).orElse(null);

            if (user == null) return;

            Notification notification = new Notification();
            notification.setMessage(dto.getMessage());
            notification.setCreateAt(new Date());
            notification.setUserModel(user);

            notificationRepository.save(notification);

            System.out.println("Notification sent to user: " + user.getEmail());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}